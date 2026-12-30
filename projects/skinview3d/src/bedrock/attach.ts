import { Box3 } from "three";
import { type BedrockGeometry, PLAYER_HEIGHT, type Vec3 } from "./geometry.js";
import type { Object3D } from "three";

/**
 * Deciding *where on the player* a piece of Bedrock geometry belongs.
 *
 * Nothing here is per-cosmetic: a cosmetic is never told what it "is". A bundle
 * is a `.geo.json` and a texture, and the geometry alone says where it goes —
 * either because it names a player bone as a bone's parent (the Bedrock way), or
 * because of where its cubes sit in the player's own coordinate space. A hat is
 * geometry above the neck; boots are geometry below the hips; a gauntlet is
 * geometry wrapped around where an arm is. New kinds of cosmetic land in the
 * right place without anything being added here.
 */

/** A group on the player model that geometry can be attached to. */
export type AttachTarget = "root" | "head" | "body" | "leftArm" | "rightArm" | "leftLeg" | "rightLeg";

/**
 * Bedrock pivots of the player model's own bones, which cosmetic geometry is
 * authored against. These are the vanilla `player.geo.json` values.
 */
export const PLAYER_PIVOTS: Record<AttachTarget, Vec3> = {
	root: [0, PLAYER_HEIGHT, 0],
	head: [0, 24, 0],
	body: [0, 24, 0],
	rightArm: [-5, 22, 0],
	leftArm: [5, 22, 0],
	rightLeg: [-1.9, 12, 0],
	leftLeg: [1.9, 12, 0],
};

/**
 * Bone names Bedrock geometry can use as a `parent` to say explicitly which
 * player bone it hangs off. `helmet` is the head's outer layer, which we treat
 * as the head.
 */
const PLAYER_BONE_NAMES: Record<string, AttachTarget> = {
	root: "root",
	head: "head",
	helmet: "head",
	hat: "head",
	body: "body",
	rightArm: "rightArm",
	right_arm: "rightArm",
	leftArm: "leftArm",
	left_arm: "leftArm",
	rightLeg: "rightLeg",
	right_leg: "rightLeg",
	leftLeg: "leftLeg",
	left_leg: "leftLeg",
};

/** The player bone a geometry `parent` refers to, if it names one at all. */
export function playerBone(parent: string): AttachTarget | null {
	return PLAYER_BONE_NAMES[parent] ?? null;
}

/** The vertical extent of a cosmetic, in Bedrock coordinates (feet at y=0). */
export interface GeometryExtent {
	minX: number;
	maxX: number;
	minY: number;
	maxY: number;
	centerX: number;
}

/** Where the neck is: geometry entirely above this is headwear. */
const NECK_Y = 23;
/** Where the hips are: geometry entirely below this is footwear. */
const HIP_Y = 13;
/** Half-width of the torso: geometry beyond this to one side is out on a limb. */
const TORSO_HALF_WIDTH = 4;
/** The band the arms occupy, from the shoulder down to the fingertips. */
const ARM_TOP_Y = 24;
const ARM_BOTTOM_Y = 12;
/** How much of a piece must sit within the arm band before it counts as worn on the arm. */
const ARM_BAND_FRACTION = 0.6;
/** How far out headwear may reach before it is something else worn up high. */
const HEAD_MAX_OFFSET = 8;
const HEAD_MAX_WIDTH = 20;

/**
 * Picks the player bone a piece of geometry belongs to, from where it sits in
 * the player's coordinate space.
 *
 * The tests run from most specific to least, and {@link "body"} is the fallback,
 * because attaching to the body is the one choice that is never actively wrong:
 * it follows the player without adding movement of its own. Anything that
 * doesn't clearly belong to a limb — wings, auras, back items, shoulder pieces —
 * ends up there, which is also where a Minecraft client puts them.
 */
export function detectAttachTarget(extent: GeometryExtent): AttachTarget {
	const { minX, maxX, minY, maxY, centerX } = extent;

	// Entirely above the neck, and no wider than a head can wear: headwear.
	// Hats, hair, ears, horns, halos and crowns all sit here.
	if (minY >= NECK_Y && Math.abs(centerX) <= HEAD_MAX_OFFSET && maxX - minX <= HEAD_MAX_WIDTH) {
		return "head";
	}

	// Entirely below the hips: footwear, on whichever leg it was drawn around.
	if (maxY <= HIP_Y) {
		return centerX < 0 ? "rightLeg" : "leftLeg";
	}

	// Out to one side and mostly within the arm band: worn on that arm. The
	// fraction test is what separates a gauntlet (all of it alongside an arm)
	// from a shoulder piece or a back item (only clipping the top of the band),
	// which should stay with the body rather than swing with the arm.
	const inBand = Math.max(0, Math.min(maxY, ARM_TOP_Y) - Math.max(minY, ARM_BOTTOM_Y));
	const height = Math.max(maxY - minY, Number.EPSILON);
	if (Math.abs(centerX) >= TORSO_HALF_WIDTH && inBand / height >= ARM_BAND_FRACTION) {
		return centerX < 0 ? "rightArm" : "leftArm";
	}

	return "body";
}

/**
 * The Bedrock-space extent of a built bone tree.
 *
 * The tree is measured as built, so cube and bone rotations are already baked
 * in — a sword rotated flat against the back is measured where it actually ends
 * up, not where its unrotated cubes were authored. The tree is in model space
 * (Y-down, origin at the neck), which flips back to Bedrock's feet-up Y here.
 */
export function measureExtent(object: Object3D): GeometryExtent | null {
	const box = new Box3().setFromObject(object);
	if (box.isEmpty()) {
		return null;
	}
	return {
		minX: box.min.x,
		maxX: box.max.x,
		minY: PLAYER_HEIGHT - box.max.y,
		maxY: PLAYER_HEIGHT - box.min.y,
		centerX: (box.min.x + box.max.x) / 2,
	};
}

/**
 * A bone that a cosmetic hangs off the player by: the root of one built tree.
 */
export interface AttachmentPoint {
	/** The geometry bone this attachment is rooted at. */
	bone: string;
	/**
	 * The player bone it hangs off, when the geometry says so itself. `null`
	 * means it has to be worked out from where the geometry sits.
	 */
	target: AttachTarget | null;
}

/** Bone names that have cubes somewhere in their subtree. */
function renderableBones(geometry: BedrockGeometry): Set<string> {
	const childrenOf = new Map<string, Array<string>>();
	for (const bone of geometry.bones) {
		const siblings = childrenOf.get(bone.parent);
		if (siblings) {
			siblings.push(bone.name);
		} else {
			childrenOf.set(bone.parent, [bone.name]);
		}
	}
	const byName = new Map(geometry.bones.map(bone => [bone.name, bone]));

	const renderable = new Set<string>();
	const visit = (name: string, seen: Set<string>): boolean => {
		if (renderable.has(name)) {
			return true;
		}
		if (seen.has(name)) {
			return false;
		}
		seen.add(name);
		const bone = byName.get(name);
		if (!bone) {
			return false;
		}
		const hasCubes = bone.cubes.length > 0 || (childrenOf.get(name) ?? []).some(child => visit(child, seen));
		if (hasCubes) {
			renderable.add(name);
		}
		return hasCubes;
	};
	for (const bone of geometry.bones) {
		visit(bone.name, new Set());
	}
	return renderable;
}

/**
 * Works out which bones of a geometry attach to the player, and to what.
 *
 * A geometry that parents bones to player bones by name is taken at its word —
 * that is how the format is meant to say where something goes, and it lets one
 * file put pieces on several body parts at once. Models exported straight out of
 * Blockbench almost never do that, so otherwise every root bone that has
 * anything to draw becomes its own attachment, to be placed by
 * {@link detectAttachTarget}. Splitting per root bone is what lets a single
 * boots file put one boot on each leg.
 */
export function resolveAttachments(geometry: BedrockGeometry): Array<AttachmentPoint> {
	const renderable = renderableBones(geometry);
	const names = new Set(geometry.bones.map(bone => bone.name));

	const declared = geometry.bones
		.filter(bone => renderable.has(bone.name) && playerBone(bone.parent) !== null)
		.map(bone => ({ bone: bone.name, target: playerBone(bone.parent) }));
	if (declared.length > 0) {
		return declared;
	}

	return geometry.bones
		.filter(bone => renderable.has(bone.name) && (bone.parent === "" || !names.has(bone.parent)))
		.map(bone => ({ bone: bone.name, target: null }));
}
