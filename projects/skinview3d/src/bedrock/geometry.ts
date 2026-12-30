import {
	BufferGeometry,
	DoubleSide,
	Euler,
	Float32BufferAttribute,
	Group,
	Mesh,
	MeshStandardMaterial,
	Quaternion,
	Texture,
	Vector3,
} from "three";

/**
 * Minecraft Bedrock / Blockbench geometry (`*.geo.json`): parsing, and building
 * a three.js object tree from it.
 *
 * Everything in this module works in Minecraft's **model space** — the frame
 * Minecraft itself poses entity models in: +Y points *down*, +X is the model's
 * left, +Z is its back, and the origin sits at the player's neck. Bedrock files
 * are authored Y-up with the origin at the feet, so `y` is flipped exactly once,
 * here, on the way in (`24 - y`, {@link PLAYER_HEIGHT}).
 *
 * Working in that frame is what keeps the rest simple: every offset and every
 * angle is converted the same way, by the one Y flip ({@link pivotOffset},
 * {@link bedrockRotation}), and nothing needs correcting again downstream.
 * {@link CosmeticObject} turns the finished tree the right way up with a single
 * 180° flip about X.
 */

/** Height of the player model in pixels; Bedrock's Y origin (the feet). */
export const PLAYER_HEIGHT = 24;

const DEG2RAD = Math.PI / 180;

export type Vec3 = [number, number, number];

/** A per-face UV rectangle (`{ "uv": [u, v], "uv_size": [w, h] }`). */
export interface BedrockFaceUV {
	uv: [number, number];
	uvSize: [number, number];
}

export type BedrockFaceName = "north" | "south" | "east" | "west" | "up" | "down";

/** Either box-style UV (a single `[u, v]` offset) or an explicit per-face map. */
export type BedrockCubeUV =
	| { type: "box"; uv: [number, number] }
	| { type: "perFace"; faces: Partial<Record<BedrockFaceName, BedrockFaceUV>> };

export interface BedrockCube {
	origin: Vec3;
	size: Vec3;
	uv: BedrockCubeUV;
	inflate: number;
	pivot: Vec3 | null;
	rotation: Vec3 | null;
	mirror: boolean;
}

export interface BedrockBone {
	name: string;
	/** The parent bone's name, or `""` when this bone is a root. */
	parent: string;
	pivot: Vec3;
	rotation: Vec3 | null;
	cubes: Array<BedrockCube>;
}

export interface BedrockGeometry {
	textureWidth: number;
	textureHeight: number;
	bones: Array<BedrockBone>;
}

function vec3(input: unknown, fallback: Vec3 = [0, 0, 0]): Vec3 {
	if (Array.isArray(input) && input.length >= 3) {
		return [Number(input[0]), Number(input[1]), Number(input[2])];
	}
	return fallback;
}

function vec2(input: unknown): [number, number] {
	if (Array.isArray(input) && input.length >= 2) {
		return [Number(input[0]) || 0, Number(input[1]) || 0];
	}
	return [0, 0];
}

function parseCubeUV(raw: unknown): BedrockCubeUV {
	if (Array.isArray(raw)) {
		return { type: "box", uv: vec2(raw) };
	}
	const faces: Partial<Record<BedrockFaceName, BedrockFaceUV>> = {};
	if (raw && typeof raw === "object") {
		for (const [name, value] of Object.entries(raw as Record<string, unknown>)) {
			const face = value as { uv?: unknown; uv_size?: unknown };
			faces[name as BedrockFaceName] = { uv: vec2(face.uv), uvSize: vec2(face.uv_size) };
		}
	}
	return { type: "perFace", faces };
}

function parseCube(raw: Record<string, unknown>): BedrockCube {
	return {
		origin: vec3(raw.origin),
		size: vec3(raw.size, [1, 1, 1]),
		uv: parseCubeUV(raw.uv),
		inflate: typeof raw.inflate === "number" ? raw.inflate : 0,
		pivot: raw.pivot ? vec3(raw.pivot) : null,
		rotation: raw.rotation ? vec3(raw.rotation) : null,
		mirror: raw.mirror === true,
	};
}

function parseBone(raw: Record<string, unknown>): BedrockBone {
	return {
		name: String(raw.name),
		parent: typeof raw.parent === "string" ? raw.parent : "",
		pivot: vec3(raw.pivot),
		rotation: raw.rotation ? vec3(raw.rotation) : null,
		cubes: Array.isArray(raw.cubes) ? raw.cubes.map(c => parseCube(c as Record<string, unknown>)) : [],
	};
}

/**
 * Parses a Bedrock `*.geo.json` document (as a parsed JSON object). Only the
 * first geometry entry is used.
 */
export function parseGeometry(json: unknown): BedrockGeometry {
	const doc = json as { "minecraft:geometry"?: Array<Record<string, unknown>> };
	const entry = doc["minecraft:geometry"]?.[0];
	if (!entry) {
		throw new Error("Invalid Bedrock geometry: missing 'minecraft:geometry' entry");
	}
	const description = (entry.description ?? {}) as { texture_width?: number; texture_height?: number };
	return {
		textureWidth: description.texture_width ?? 16,
		textureHeight: description.texture_height ?? 16,
		bones: Array.isArray(entry.bones) ? entry.bones.map(b => parseBone(b as Record<string, unknown>)) : [],
	};
}

/**
 * A Bedrock point expressed relative to a Bedrock reference point, in model
 * space: `x` and `z` keep their authored sign, `y` flips (Bedrock is Y-up,
 * model space is Y-down).
 */
export function pivotOffset(point: Vec3, reference: Vec3): Vec3 {
	return [point[0] - reference[0], reference[1] - point[1], point[2] - reference[2]];
}

/**
 * Bedrock rotation angles (degrees) as radians in model space.
 *
 * The angles are used exactly as authored. It is tempting to reason that because
 * Bedrock is Y-up and model space is Y-down, the X and Z angles must be negated —
 * but Blockbench writes them in the flipped sense already, so they are correct as
 * they stand and negating them turns every rotated piece the wrong way (it swept
 * the Heat Wings' blade fan down instead of out, and folded wings over the
 * player's head). Checked against Polyfrost's own cover renders.
 */
export function bedrockRotation(rotation: Vec3): Vec3 {
	return [rotation[0] * DEG2RAD, rotation[1] * DEG2RAD, rotation[2] * DEG2RAD];
}

/** A Bedrock point in model space, relative to the player model's origin. */
export function toModelSpace(point: Vec3): Vec3 {
	return [point[0], PLAYER_HEIGHT - point[1], point[2]];
}

/** A cube corner in model space, relative to its bone's pivot. */
type Corner = Vec3;

/**
 * Cubes thinner than this are treated as flat "billboards" and given a little
 * thickness, so their two sides don't z-fight.
 */
const BILLBOARD_EPSILON = 1e-4;
const BILLBOARD_HALF_THICKNESS = 0.01;

interface CubeBounds {
	minX: number;
	minY: number;
	minZ: number;
	maxX: number;
	maxY: number;
	maxZ: number;
}

/** A cube's bounds in model space, relative to its bone's pivot. */
function computeBounds(cube: BedrockCube, bonePivot: Vec3): CubeBounds {
	const [ox, oy, oz] = cube.origin;
	const endX = ox + cube.size[0];
	const endY = oy + cube.size[1];
	const endZ = oz + cube.size[2];
	const inflate = cube.inflate;

	const minX = Math.min(ox, endX) - bonePivot[0] - inflate;
	const maxX = Math.max(ox, endX) - bonePivot[0] + inflate;
	const minYUp = Math.min(oy, endY);
	const maxYUp = Math.max(oy, endY);
	let minZ = Math.min(oz, endZ) - bonePivot[2] - inflate;
	let maxZ = Math.max(oz, endZ) - bonePivot[2] + inflate;

	if (maxZ - minZ < BILLBOARD_EPSILON) {
		const centerZ = (minZ + maxZ) / 2;
		minZ = centerZ - BILLBOARD_HALF_THICKNESS;
		maxZ = centerZ + BILLBOARD_HALF_THICKNESS;
	}

	return {
		minX,
		maxX,
		// Bedrock Y-up becomes model-space Y-down.
		minY: -(maxYUp - bonePivot[1]) - inflate,
		maxY: -(minYUp - bonePivot[1]) + inflate,
		minZ,
		maxZ,
	};
}

/** A cube's rotation pivot, in model space relative to its bone's pivot. */
function cubeRotationPivot(cube: BedrockCube, bonePivot: Vec3): Corner {
	const pivot = cube.pivot ?? [
		cube.origin[0] + cube.size[0] / 2,
		cube.origin[1] + cube.size[1] / 2,
		cube.origin[2] + cube.size[2] / 2,
	];
	return pivotOffset(pivot, bonePivot);
}

interface QuadSink {
	positions: Array<number>;
	uvs: Array<number>;
	textureWidth: number;
	textureHeight: number;
	/** The cube is inside out (a negative `size`): reverse the winding. */
	reversed: boolean;
	/** Bedrock `"mirror": true`: flip the texture horizontally, geometry intact. */
	flipU: boolean;
}

/** Emits one textured quad, as two triangles. */
function emitQuad(
	sink: QuadSink,
	corners: [Corner, Corner, Corner, Corner],
	u0In: number,
	v0: number,
	u1In: number,
	v1: number
): void {
	const u0 = sink.flipU ? u1In : u0In;
	const u1 = sink.flipU ? u0In : u1In;
	if (Math.abs(u1 - u0) < BILLBOARD_EPSILON || Math.abs(v1 - v0) < BILLBOARD_EPSILON) {
		return;
	}

	const tw = sink.textureWidth;
	const th = sink.textureHeight;
	// three.js textures are V-flipped relative to the image, hence `1 - v`.
	const mapped: Array<{ c: Corner; u: number; v: number }> = [
		{ c: corners[0], u: u1 / tw, v: 1 - v0 / th },
		{ c: corners[1], u: u0 / tw, v: 1 - v0 / th },
		{ c: corners[2], u: u0 / tw, v: 1 - v1 / th },
		{ c: corners[3], u: u1 / tw, v: 1 - v1 / th },
	];
	if (sink.reversed) {
		mapped.reverse();
	}

	for (const index of [0, 1, 2, 0, 2, 3]) {
		const m = mapped[index];
		sink.positions.push(m.c[0], m.c[1], m.c[2]);
		sink.uvs.push(m.u, m.v);
	}
}

/**
 * Cube corners, indexed as `[n0, n1, n2, n3, s0, s1, s2, s3]` — the four corners
 * of the north (-Z, the side the model faces) face, then the south face.
 */
const FACE_CORNERS: Record<BedrockFaceName, [number, number, number, number]> = {
	north: [1, 0, 3, 2],
	south: [4, 5, 6, 7],
	east: [5, 1, 2, 6],
	west: [0, 4, 7, 3],
	up: [2, 3, 7, 6],
	down: [5, 4, 0, 1],
};

/** Appends one cube's quads to `sink`. */
function buildCube(cube: BedrockCube, bonePivot: Vec3, sink: QuadSink): void {
	const b = computeBounds(cube, bonePivot);

	const corners: Array<Corner> = [
		[b.minX, b.minY, b.minZ],
		[b.maxX, b.minY, b.minZ],
		[b.maxX, b.maxY, b.minZ],
		[b.minX, b.maxY, b.minZ],
		[b.minX, b.minY, b.maxZ],
		[b.maxX, b.minY, b.maxZ],
		[b.maxX, b.maxY, b.maxZ],
		[b.minX, b.maxY, b.maxZ],
	];

	if (cube.rotation) {
		const pivot = cubeRotationPivot(cube, bonePivot);
		const rotation = new Quaternion().setFromEuler(new Euler(...bedrockRotation(cube.rotation), "XYZ"));
		const scratch = new Vector3();
		for (let i = 0; i < corners.length; i++) {
			const c = corners[i];
			scratch.set(c[0] - pivot[0], c[1] - pivot[1], c[2] - pivot[2]).applyQuaternion(rotation);
			corners[i] = [scratch.x + pivot[0], scratch.y + pivot[1], scratch.z + pivot[2]];
		}
	}

	const face = (indices: [number, number, number, number]): [Corner, Corner, Corner, Corner] => [
		corners[indices[0]],
		corners[indices[1]],
		corners[indices[2]],
		corners[indices[3]],
	];

	if (cube.uv.type === "perFace") {
		for (const [name, uv] of Object.entries(cube.uv.faces) as Array<[BedrockFaceName, BedrockFaceUV]>) {
			const indices = FACE_CORNERS[name];
			if (indices) {
				emitQuad(sink, face(indices), uv.uv[0], uv.uv[1], uv.uv[0] + uv.uvSize[0], uv.uv[1] + uv.uvSize[1]);
			}
		}
		return;
	}

	// Box UV: Minecraft's classic cross unwrap. Blockbench floors the dimensions
	// it lays the net out with, so we have to as well or every rect is off.
	const width = Math.floor(Math.abs(cube.size[0]));
	const height = Math.floor(Math.abs(cube.size[1]));
	const depth = Math.floor(Math.abs(cube.size[2]));

	const [u0, v0] = cube.uv.uv;
	const u1 = u0 + depth;
	const u2 = u1 + width;
	const u3 = u2 + depth;
	const v1 = v0 + depth;
	const v2 = v1 + height;

	if (Math.abs(cube.size[2]) < BILLBOARD_EPSILON) {
		// A flat cube is a billboard: one quad, no edges. The material is double
		// sided, so a single quad already shows from both sides.
		//
		// The reference emits a second, mirrored quad a hundredth of a pixel behind
		// this one so that the back reads the right way round too. Do not: at that
		// separation the two are the same depth once projected, and since equal
		// depths let the later fragment win, the mirrored one covers the real one —
		// which drew the Heat Wings' blades back to front, tapering into the body
		// instead of out from it.
		emitQuad(sink, face(FACE_CORNERS.north), u1, v1, u2, v2);
		return;
	}

	emitQuad(sink, face(FACE_CORNERS.down), u1, v1, u2, v0);
	emitQuad(sink, face(FACE_CORNERS.up), u2, v0, u2 + width, v1);
	emitQuad(sink, face(FACE_CORNERS.west), u0, v1, u1, v2);
	emitQuad(sink, face(FACE_CORNERS.north), u1, v1, u2, v2);
	emitQuad(sink, face(FACE_CORNERS.east), u2, v1, u3, v2);
	emitQuad(sink, face(FACE_CORNERS.south), u3, v1, u3 + width, v2);
}

/** Builds every cube of one bone into a single mesh, or `null` if it has none. */
function buildBoneMesh(
	bone: BedrockBone,
	material: MeshStandardMaterial,
	textureWidth: number,
	textureHeight: number
): Mesh | null {
	if (bone.cubes.length === 0) {
		return null;
	}

	const sink: QuadSink = { positions: [], uvs: [], textureWidth, textureHeight, reversed: false, flipU: false };
	for (const cube of bone.cubes) {
		sink.reversed = cube.size[0] < 0;
		sink.flipU = cube.mirror;
		buildCube(cube, bone.pivot, sink);
	}
	if (sink.positions.length === 0) {
		return null;
	}

	const geometry = new BufferGeometry();
	geometry.setAttribute("position", new Float32BufferAttribute(sink.positions, 3));
	geometry.setAttribute("uv", new Float32BufferAttribute(sink.uvs, 2));
	geometry.computeVertexNormals();
	const mesh = new Mesh(geometry, material);
	mesh.name = bone.name;
	return mesh;
}

/**
 * Creates the material cosmetics are drawn with.
 *
 * Cutout, not blended: alpha-tested in the *opaque* pass so faces depth-sort
 * against each other correctly. (`transparent: true` sorts per object, which
 * makes a solid cube's own faces show through one another.) Double sided,
 * matching Minecraft's `entityCutoutNoCull`, and pulled very slightly toward the
 * camera so a cosmetic resting on the player's skin wins the depth test instead
 * of z-fighting it.
 */
export function createCosmeticMaterial(texture: Texture): MeshStandardMaterial {
	return new MeshStandardMaterial({
		map: texture,
		side: DoubleSide,
		transparent: false,
		alphaTest: 0.5,
		polygonOffset: true,
		polygonOffsetFactor: -1,
		polygonOffsetUnits: -1,
	});
}

/** A built bone tree, in model space, plus its bones by name for animation. */
export interface BuiltGeometry {
	root: Group;
	bones: Map<string, Group>;
}

/**
 * Builds the bone subtree rooted at `rootBone` into a three.js group, in model
 * space.
 *
 * `origin` places the root bone relative to whatever the tree hangs off (see
 * {@link resolveAttachments}); every descendant is placed relative to its
 * parent's pivot. Bone rotations are applied exactly as authored, in Bedrock's
 * ZYX order.
 */
export function buildGeometry(
	geometry: BedrockGeometry,
	rootBone: string,
	origin: Vec3,
	material: MeshStandardMaterial,
	textureWidth: number,
	textureHeight: number
): BuiltGeometry {
	const byName = new Map(geometry.bones.map(bone => [bone.name, bone]));
	const childrenOf = new Map<string, Array<BedrockBone>>();
	for (const bone of geometry.bones) {
		const siblings = childrenOf.get(bone.parent);
		if (siblings) {
			siblings.push(bone);
		} else {
			childrenOf.set(bone.parent, [bone]);
		}
	}

	const bones = new Map<string, Group>();

	const build = (bone: BedrockBone, position: Vec3): Group => {
		const group = new Group();
		group.name = bone.name;
		group.position.set(...position);
		group.rotation.order = "ZYX";
		if (bone.rotation) {
			group.rotation.set(...bedrockRotation(bone.rotation));
		}

		const mesh = buildBoneMesh(bone, material, textureWidth, textureHeight);
		if (mesh) {
			group.add(mesh);
		}

		bones.set(bone.name, group);
		for (const child of childrenOf.get(bone.name) ?? []) {
			// A bone may legitimately name itself as its own parent's child only
			// once; guard against cycles in hand-edited files.
			if (!bones.has(child.name)) {
				group.add(build(child, pivotOffset(child.pivot, bone.pivot)));
			}
		}
		return group;
	};

	const root = byName.get(rootBone);
	if (!root) {
		throw new Error(`Bedrock geometry has no bone named '${rootBone}'`);
	}
	return { root: build(root, origin), bones };
}
