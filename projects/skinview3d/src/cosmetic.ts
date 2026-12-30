import { Group, Mesh, type MeshStandardMaterial } from "three";
import type { BedrockAnimation } from "./bedrock/animation.js";
import type { AttachTarget } from "./bedrock/attach.js";
import { bedrockRotation, type BuiltGeometry, type Vec3 } from "./bedrock/geometry.js";

/**
 * A custom cosmetic: Bedrock geometry worn on the player, optionally animated.
 *
 * A cosmetic is made of one or more {@link CosmeticPart | parts}, one per bone
 * that attaches to the player, so a single file can dress several body parts at
 * once — a pair of boots is one cosmetic with a part on each leg.
 *
 * Parts are built in Minecraft's model space (see `bedrock/geometry.ts`). Each
 * one hangs under a *mount* group that turns that space the right way up: a
 * single 180° flip about X, which is the whole of the conversion. The player
 * object positions the mount when the cosmetic is equipped.
 */

export interface CosmeticPartInput {
	/** The player bone this part is worn on. */
	target: AttachTarget;
	/** The built bone tree, in model space. */
	built: BuiltGeometry;
	/** Bedrock animation driving this part's bones, if it has one. */
	animation: BedrockAnimation | null;
}

interface BaseTransform {
	position: Vec3;
	rotation: Vec3;
	scale: Vec3;
}

export interface CosmeticPart extends CosmeticPartInput {
	/** The group attached to the player; carries the model-space flip. */
	readonly mount: Group;
}

interface InternalPart extends CosmeticPart {
	baseTransforms: Map<string, BaseTransform>;
	/** Where the built tree sits before any {@link CosmeticObject.offset}. */
	origin: Vec3;
}

export class CosmeticObject {
	/** When `true`, {@link update} is a no-op and the animation is frozen. */
	paused = false;

	private readonly internalParts: Array<InternalPart> = [];
	private readonly material: MeshStandardMaterial;
	private time = 0;

	constructor(parts: Array<CosmeticPartInput>, material: MeshStandardMaterial) {
		this.material = material;

		for (const part of parts) {
			const mount = new Group();
			mount.name = `cosmetic.${part.target}`;
			// Minecraft's model space is Y-down and faces away from the camera;
			// turning it 180° about X is the entire conversion to player space.
			mount.rotation.x = Math.PI;
			mount.add(part.built.root);

			// Remember each bone's rest pose, so animation deltas apply on top of it.
			const baseTransforms = new Map<string, BaseTransform>();
			for (const [name, group] of part.built.bones) {
				baseTransforms.set(name, {
					position: [group.position.x, group.position.y, group.position.z],
					rotation: [group.rotation.x, group.rotation.y, group.rotation.z],
					scale: [group.scale.x, group.scale.y, group.scale.z],
				});
			}

			const root = part.built.root;
			this.internalParts.push({
				...part,
				mount,
				baseTransforms,
				origin: [root.position.x, root.position.y, root.position.z],
			});
		}
	}

	/** The parts of this cosmetic, one per attachment point. */
	get parts(): ReadonlyArray<CosmeticPart> {
		return this.internalParts;
	}

	get animated(): boolean {
		return this.internalParts.some(part => part.animation !== null);
	}

	/**
	 * Nudges the whole cosmetic away from the body, for pieces authored to sit
	 * partly *inside* it (a sword sheathed flat on the back, say) which the
	 * player's skin then correctly hides — looking like the skin clips through
	 * the cosmetic.
	 *
	 * In the player's own frame: `+x` is their left, `+y` up, `+z` the way they
	 * face.
	 */
	set offset(offset: Vec3) {
		for (const part of this.internalParts) {
			// The mount is flipped, so undo the flip to keep the axes as documented.
			part.built.root.position.set(part.origin[0] + offset[0], part.origin[1] - offset[1], part.origin[2] - offset[2]);
		}
	}

	/** Advances the animation by `deltaSeconds` and poses the bones. */
	update(deltaSeconds: number): void {
		if (this.paused || !this.animated) {
			return;
		}
		this.time += deltaSeconds;

		for (const part of this.internalParts) {
			if (part.animation === null) {
				continue;
			}
			for (const [name, transform] of part.animation.sample(this.time)) {
				const group = part.built.bones.get(name);
				const base = part.baseTransforms.get(name);
				if (!group || !base) {
					continue;
				}
				if (transform.position) {
					// Positions are authored Y-up, the model is posed Y-down.
					group.position.set(
						base.position[0] + transform.position[0],
						base.position[1] - transform.position[1],
						base.position[2] + transform.position[2]
					);
				}
				if (transform.rotation) {
					// Same convention as the rest pose: used exactly as authored.
					const [x, y, z] = bedrockRotation(transform.rotation);
					group.rotation.set(base.rotation[0] + x, base.rotation[1] + y, base.rotation[2] + z);
				}
				if (transform.scale) {
					group.scale.set(
						base.scale[0] * transform.scale[0],
						base.scale[1] * transform.scale[1],
						base.scale[2] * transform.scale[2]
					);
				}
			}
		}
	}

	/** Resets the animation clock and returns every bone to its rest pose. */
	resetAnimation(): void {
		this.time = 0;
		for (const part of this.internalParts) {
			for (const [name, base] of part.baseTransforms) {
				const group = part.built.bones.get(name);
				if (group) {
					group.position.set(...base.position);
					group.rotation.set(...base.rotation);
					group.scale.set(...base.scale);
				}
			}
		}
	}

	get visible(): boolean {
		return this.internalParts.every(part => part.mount.visible);
	}

	set visible(value: boolean) {
		for (const part of this.internalParts) {
			part.mount.visible = value;
		}
	}

	/** Frees the GPU resources owned by this cosmetic. */
	dispose(): void {
		this.material.map?.dispose();
		this.material.dispose();
		for (const part of this.internalParts) {
			part.mount.traverse(object => {
				if (object instanceof Mesh) {
					object.geometry.dispose();
				}
			});
		}
	}
}
