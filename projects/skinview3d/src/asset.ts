import { unzipSync } from "fflate";
import type { Vec3 } from "./bedrock/geometry.js";
import type { CosmeticObject } from "./cosmetic.js";
import type { BackEquipment } from "./model.js";
import type { SkinViewer } from "./viewer.js";

/**
 * Equipping a cosmetic straight from a downloaded asset, with
 * {@link loadCosmeticAsset}.
 *
 * An asset is whatever the cosmetic was published as: a `.zip` bundle (one
 * cosmetic, or a whole pack), or a bare `.png` for a plain cape. Bundles are
 * unzipped in memory, the files that make up the cosmetic are picked out, and
 * the viewer is handed them — nothing is written to disk and no extra requests
 * are made.
 *
 * Nothing here needs to be told what kind of cosmetic it is looking at: a bundle
 * with geometry in it is worn, one without is a cape.
 */

/** The files of an unzipped archive, keyed by path. */
export type AssetFiles = Record<string, Uint8Array>;

export interface CosmeticAssetOptions {
	/**
	 * Restricts the search to files whose path contains this string. Use it to
	 * pick one cosmetic out of a pack holding several (e.g. its folder name,
	 * `"bone_wings"`).
	 */
	name?: string;

	/** The name of the animation to use, when the file holds more than one. */
	animationName?: string;

	/**
	 * Nudges the cosmetic away from the body.
	 *
	 * @see {@link CosmeticLoadOptions.offset}
	 */
	offset?: number | Vec3;

	/**
	 * Whether to show the cape texture of a cape asset as a `"cape"` or an
	 * `"elytra"`.
	 *
	 * @defaultValue `"cape"`
	 */
	backEquipment?: BackEquipment;

	/**
	 * How fast to play an animated cape, in frames per second.
	 *
	 * @defaultValue `10`
	 */
	capeFps?: number;

	/** Whether to show the cosmetic immediately. @defaultValue `true` */
	makeVisible?: boolean;
}

/** The files chosen out of an asset by {@link selectCosmeticFiles}. */
export interface SelectedCosmeticFiles {
	/** Geometry files, or an empty array when the asset is a cape. */
	geometry: Array<string>;
	/** The texture, or `undefined` when the asset holds no image at all. */
	texture?: string;
	animation?: string;
}

function isSlim(path: string): boolean {
	return /slim/i.test(path);
}

/**
 * Picks the files that make up one cosmetic out of an unzipped asset.
 *
 * Pure and synchronous, so it can be tested without a viewer. A bundle that ships
 * both a wide and a slim version of its geometry is narrowed to the one that fits
 * the player; everything else present is loaded, because a file that is there is
 * part of the cosmetic.
 */
export function selectCosmeticFiles(
	files: AssetFiles,
	options: CosmeticAssetOptions & { slim?: boolean } = {}
): SelectedCosmeticFiles {
	const paths = Object.keys(files).filter(
		path => !path.endsWith("/") && !path.includes("__MACOSX") && (!options.name || path.includes(options.name))
	);
	const wantSlim = options.slim === true;

	// `player.geo.json` is the reference player model some bundles ship, not part
	// of the cosmetic.
	let geometry = paths.filter(path => path.endsWith(".geo.json") && !path.endsWith("player.geo.json"));
	const fitting = geometry.filter(path => isSlim(path) === wantSlim);
	if (fitting.length > 0 && fitting.length < geometry.length) {
		geometry = fitting;
	}

	const images = paths.filter(path => path.endsWith(".png") || path.endsWith(".sheet"));
	// An animated cape ships both a still frame and the sheet; prefer the sheet.
	const texture =
		images.find(path => path.endsWith(".sheet")) ?? images.find(path => isSlim(path) === wantSlim) ?? images[0];

	const animation = paths.find(path => path.endsWith(".animation.json") && !path.endsWith(".emote.json"));

	return { geometry, texture, animation };
}

/** Whether `bytes` is a zip archive, rather than a bare texture. */
function isZip(bytes: Uint8Array): boolean {
	return bytes.length >= 2 && bytes[0] === 0x50 && bytes[1] === 0x4b;
}

async function toBytes(asset: ArrayBuffer | Uint8Array | string): Promise<Uint8Array> {
	if (typeof asset === "string") {
		const response = await fetch(asset);
		if (!response.ok) {
			throw new Error(`Failed to fetch ${asset}: ${response.status} ${response.statusText}`);
		}
		return new Uint8Array(await response.arrayBuffer());
	}
	return asset instanceof Uint8Array ? asset : new Uint8Array(asset);
}

/** Runs `use` with a blob URL for `bytes`, revoking it afterwards. */
async function withObjectURL<T>(bytes: Uint8Array, use: (url: string) => Promise<T>): Promise<T> {
	// A blob URL goes through the same image-loading path as a remote texture, so
	// three.js handles it identically (unlike a raw ImageBitmap).
	const url = URL.createObjectURL(new Blob([bytes], { type: "image/png" }));
	try {
		return await use(url);
	} finally {
		URL.revokeObjectURL(url);
	}
}

/**
 * Loads a cosmetic asset and equips it on the viewer.
 *
 * `asset` may be the bytes of a `.zip` bundle or of a bare `.png` cape
 * (`ArrayBuffer` / `Uint8Array`), or a URL to fetch either from.
 *
 * What the asset *is* comes from what is inside it. A bundle containing
 * geometry is worn on the body part its geometry is drawn around; one holding
 * only a texture is a cape, and a tall texture is an animated one. Use
 * {@link CosmeticAssetOptions.name} to pick a single cosmetic out of a pack.
 *
 * @returns The equipped {@link CosmeticObject}, or `null` if the asset was a
 * cape (which the player wears through {@link SkinViewer.loadCape} instead).
 *
 * @example
 * ```ts
 * const bytes = new Uint8Array(await file.arrayBuffer());
 * await loadCosmeticAsset(viewer, bytes);
 * // one cosmetic out of a pack:
 * await loadCosmeticAsset(viewer, packUrl, { name: "basic_boots" });
 * ```
 */
export async function loadCosmeticAsset(
	viewer: SkinViewer,
	asset: ArrayBuffer | Uint8Array | string,
	options: CosmeticAssetOptions = {}
): Promise<CosmeticObject | null> {
	const bytes = await toBytes(asset);

	// A bare image is a cape: there is nothing else it could be.
	if (!isZip(bytes)) {
		await withObjectURL(bytes, url =>
			viewer.loadCape(url, {
				backEquipment: options.backEquipment,
				animationFps: options.capeFps,
				makeVisible: options.makeVisible,
			})
		);
		return null;
	}

	const files = unzipSync(bytes);
	const selected = selectCosmeticFiles(files, {
		...options,
		slim: viewer.playerObject.skin.modelType === "slim",
	});

	if (selected.texture === undefined) {
		throw new Error("Cosmetic asset holds no texture");
	}
	const textureBytes = files[selected.texture];
	if (textureBytes === undefined) {
		throw new Error(`Texture not found in asset: ${selected.texture}`);
	}

	if (selected.geometry.length === 0) {
		await withObjectURL(textureBytes, url =>
			viewer.loadCape(url, {
				backEquipment: options.backEquipment,
				animationFps: options.capeFps,
				makeVisible: options.makeVisible,
			})
		);
		return null;
	}

	const decoder = new TextDecoder();
	const readJson = (path: string): object => {
		const raw = files[path];
		if (raw === undefined) {
			throw new Error(`File not found in asset: ${path}`);
		}
		return JSON.parse(decoder.decode(raw)) as object;
	};

	return withObjectURL(textureBytes, url =>
		viewer.loadCosmetic({
			geometry: selected.geometry.map(readJson),
			texture: url,
			animation: selected.animation === undefined ? undefined : readJson(selected.animation),
			animationName: options.animationName,
			offset: options.offset,
			makeVisible: options.makeVisible,
		})
	);
}
