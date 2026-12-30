import type { Vec3 } from "./geometry.js";

/**
 * Minecraft Bedrock / Blockbench keyframe animation (`*.animation.json`).
 *
 * Parses the keyframe tables and samples them at a given time, honoring
 * `linear` / `step` / `catmullrom` interpolation and `pre`/`post` discontinuity
 * values. The result is a set of per-bone rotation / position / scale deltas that
 * {@link CosmeticObject} applies on top of each bone's rest pose.
 *
 * This is deliberately independent of the player-pose {@link PlayerAnimation}
 * system — cosmetic animations loop on their own clock.
 */

type LerpMode = "linear" | "step" | "catmullrom";

interface Keyframe {
	time: number;
	pre: Vec3;
	post: Vec3;
	lerp: LerpMode;
}

interface Channel {
	keyframes: Array<Keyframe>;
}

interface BoneChannels {
	rotation?: Channel;
	position?: Channel;
	scale?: Channel;
}

export interface BoneTransform {
	rotation?: Vec3;
	position?: Vec3;
	scale?: Vec3;
}

function toVec3(input: unknown, fallback: Vec3): Vec3 {
	if (Array.isArray(input) && input.length >= 3) {
		return [Number(input[0]), Number(input[1]), Number(input[2])];
	}
	if (typeof input === "number") {
		return [input, input, input];
	}
	return fallback;
}

function parseKeyframe(time: number, raw: unknown, fallback: Vec3): Keyframe {
	if (Array.isArray(raw) || typeof raw === "number") {
		const value = toVec3(raw, fallback);
		return { time, pre: value, post: value, lerp: "linear" };
	}
	const obj = (raw ?? {}) as { pre?: unknown; post?: unknown; lerp_mode?: string };
	const post = obj.post !== undefined ? toVec3(obj.post, fallback) : toVec3(raw, fallback);
	const pre = obj.pre !== undefined ? toVec3(obj.pre, post) : post;
	const lerp: LerpMode = obj.lerp_mode === "catmullrom" ? "catmullrom" : obj.lerp_mode === "step" ? "step" : "linear";
	return { time, pre, post, lerp };
}

function parseChannel(raw: unknown, fallback: Vec3): Channel | undefined {
	if (!raw || typeof raw !== "object") {
		return undefined;
	}
	const keyframes: Array<Keyframe> = [];
	for (const [timeStr, value] of Object.entries(raw as Record<string, unknown>)) {
		const time = Number(timeStr);
		if (Number.isNaN(time)) {
			continue;
		}
		keyframes.push(parseKeyframe(time, value, fallback));
	}
	keyframes.sort((a, b) => a.time - b.time);
	return keyframes.length > 0 ? { keyframes } : undefined;
}

function catmullRom(p0: number, p1: number, p2: number, p3: number, t: number): number {
	const t2 = t * t;
	const t3 = t2 * t;
	return 0.5 * (2 * p1 + (-p0 + p2) * t + (2 * p0 - 5 * p1 + 4 * p2 - p3) * t2 + (-p0 + 3 * p1 - 3 * p2 + p3) * t3);
}

function sampleChannel(channel: Channel, time: number, fallback: Vec3): Vec3 {
	const kfs = channel.keyframes;
	if (kfs.length === 1) {
		return kfs[0].post;
	}
	if (time <= kfs[0].time) {
		return kfs[0].pre;
	}
	if (time >= kfs[kfs.length - 1].time) {
		return kfs[kfs.length - 1].post;
	}

	let i = 0;
	while (i < kfs.length - 1 && kfs[i + 1].time <= time) {
		i++;
	}
	const from = kfs[i];
	const to = kfs[i + 1];
	const span = to.time - from.time;
	const alpha = span === 0 ? 0 : (time - from.time) / span;

	const catmull = from.lerp === "catmullrom" || to.lerp === "catmullrom";
	const result: Vec3 = [...fallback];
	for (let axis = 0; axis < 3; axis++) {
		const a = from.post[axis];
		const b = to.pre[axis];
		if (from.lerp === "step") {
			result[axis] = a;
		} else if (catmull) {
			const prev = kfs[i - 1] ?? from;
			const next = kfs[i + 2] ?? to;
			result[axis] = catmullRom(prev.post[axis], a, b, next.pre[axis], alpha);
		} else {
			result[axis] = a + (b - a) * alpha;
		}
	}
	return result;
}

export class BedrockAnimation {
	/** Animation length in seconds. */
	readonly length: number;
	readonly loop: boolean;
	private readonly bones: Map<string, BoneChannels>;

	private constructor(length: number, loop: boolean, bones: Map<string, BoneChannels>) {
		this.length = length;
		this.loop = loop;
		this.bones = bones;
	}

	/** Names of the bones this animation drives. */
	get boneNames(): Array<string> {
		return [...this.bones.keys()];
	}

	/**
	 * Samples every animated bone at `time` (seconds), returning the transform
	 * deltas to apply on top of each bone's rest pose. Rotation values are in
	 * degrees (as authored); the caller converts to radians.
	 */
	sample(time: number): Map<string, BoneTransform> {
		let t = time;
		if (this.length > 0) {
			t = this.loop ? ((time % this.length) + this.length) % this.length : Math.min(time, this.length);
		}
		const out = new Map<string, BoneTransform>();
		for (const [name, channels] of this.bones) {
			const transform: BoneTransform = {};
			if (channels.rotation) {
				transform.rotation = sampleChannel(channels.rotation, t, [0, 0, 0]);
			}
			if (channels.position) {
				transform.position = sampleChannel(channels.position, t, [0, 0, 0]);
			}
			if (channels.scale) {
				transform.scale = sampleChannel(channels.scale, t, [1, 1, 1]);
			}
			out.set(name, transform);
		}
		return out;
	}

	/**
	 * Parses a Bedrock `*.animation.json` document. If `animationName` is omitted,
	 * the first animation in the file is used.
	 */
	static parse(json: unknown, animationName?: string): BedrockAnimation {
		const doc = json as { animations?: Record<string, unknown> };
		const animations = doc.animations ?? {};
		const key = animationName ?? Object.keys(animations)[0];
		const anim = (key ? animations[key] : undefined) as
			| { loop?: boolean; animation_length?: number; bones?: Record<string, unknown> }
			| undefined;
		if (!anim) {
			throw new Error("Invalid Bedrock animation: no animations found");
		}

		const bones = new Map<string, BoneChannels>();
		for (const [boneName, raw] of Object.entries(anim.bones ?? {})) {
			const channelsRaw = raw as { rotation?: unknown; position?: unknown; scale?: unknown };
			const channels: BoneChannels = {
				rotation: parseChannel(channelsRaw.rotation, [0, 0, 0]),
				position: parseChannel(channelsRaw.position, [0, 0, 0]),
				scale: parseChannel(channelsRaw.scale, [1, 1, 1]),
			};
			bones.set(boneName, channels);
		}

		return new BedrockAnimation(anim.animation_length ?? 0, anim.loop === true, bones);
	}
}
