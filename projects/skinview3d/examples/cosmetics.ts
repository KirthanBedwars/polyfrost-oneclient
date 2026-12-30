import * as skinview3d from "../src/skinview3d";
import type { ModelType } from "skinview-utils";

/**
 * A test bench for custom cosmetics: drop in the files a real application would
 * have — a published `.zip` bundle, a bare cape `.png`, or the loose
 * `.geo.json` / `.png` / `.animation.json` out of one — and see where they land
 * on the player.
 *
 * Nothing here tells the library what a cosmetic is. Files are routed by what is
 * inside them, the same way `loadCosmeticAsset` does at runtime, and the body
 * part each piece ends up on is whatever the geometry resolved to.
 */

const element = <T extends HTMLElement>(id: string): T => document.getElementById(id) as T;

const canvas = element<HTMLCanvasElement>("viewer");
const logList = element<HTMLUListElement>("log");
const equippedList = element<HTMLUListElement>("equipped");

const viewer = new skinview3d.SkinViewer({
	canvas,
	width: 600,
	height: 760,
	skin: "img/hacksore.png",
});
viewer.autoRotate = true;
viewer.animation = new skinview3d.IdleAnimation();
viewer.zoom = 0.62;

// Handy for poking at things from the browser console.
(window as unknown as { __viewer: skinview3d.SkinViewer }).__viewer = viewer;

function log(message: string, isError = false): void {
	const item = document.createElement("li");
	item.textContent = message;
	if (isError) {
		item.className = "error";
	}
	logList.prepend(item);
	while (logList.children.length > 40) {
		logList.lastChild?.remove();
	}
}

/* ------------------------------------------------------------------ equipped */

interface Entry {
	name: string;
	/** `null` for a cape, which the player wears through `loadCape`. */
	cosmetic: skinview3d.CosmeticObject | null;
}

const entries: Array<Entry> = [];

function removeEntry(entry: Entry): void {
	if (entry.cosmetic === null) {
		viewer.resetCape();
	} else {
		viewer.removeCosmetic(entry.cosmetic);
	}
	entries.splice(entries.indexOf(entry), 1);
	renderEquipped();
}

function renderEquipped(): void {
	equippedList.textContent = "";
	if (entries.length === 0) {
		const empty = document.createElement("li");
		empty.className = "empty";
		empty.textContent = "Nothing equipped yet.";
		equippedList.append(empty);
		return;
	}

	for (const entry of entries) {
		const item = document.createElement("li");

		const name = document.createElement("div");
		name.className = "name";
		const label = document.createElement("span");
		label.textContent = entry.name;
		const remove = document.createElement("button");
		remove.className = "link";
		remove.textContent = "remove";
		remove.addEventListener("click", () => removeEntry(entry));
		name.append(label, remove);

		const targets = document.createElement("div");
		targets.className = "targets";
		targets.textContent =
			entry.cosmetic === null ? "cape" : entry.cosmetic.parts.map(part => part.target).join(" + ") || "nothing to draw";
		item.append(name, targets);

		if (entry.cosmetic !== null) {
			const cosmetic = entry.cosmetic;
			const controls = document.createElement("div");
			controls.className = "controls";

			const visible = document.createElement("label");
			const visibleBox = document.createElement("input");
			visibleBox.type = "checkbox";
			visibleBox.checked = cosmetic.visible;
			visibleBox.addEventListener("change", () => (cosmetic.visible = visibleBox.checked));
			visible.append(visibleBox, document.createTextNode(" show"));

			const animate = document.createElement("label");
			const animateBox = document.createElement("input");
			animateBox.type = "checkbox";
			animateBox.checked = !cosmetic.paused;
			animateBox.disabled = !cosmetic.animated;
			animateBox.addEventListener("change", () => (cosmetic.paused = !animateBox.checked));
			animate.append(animateBox, document.createTextNode(cosmetic.animated ? " animate" : " (no animation)"));

			const offset = document.createElement("label");
			const offsetRange = document.createElement("input");
			offsetRange.type = "range";
			offsetRange.min = "-2";
			offsetRange.max = "4";
			offsetRange.step = "0.25";
			offsetRange.value = "0";
			const offsetValue = document.createElement("span");
			offsetValue.textContent = "0";
			offsetRange.addEventListener("input", () => {
				const amount = Number(offsetRange.value);
				// Matches `offset: number` on the load options: push it backwards.
				cosmetic.offset = [0, 0, -amount];
				offsetValue.textContent = offsetRange.value;
			});
			offset.append(document.createTextNode("offset "), offsetRange, document.createTextNode(" "), offsetValue);

			controls.append(visible, animate, offset);
			item.append(controls);
		}

		equippedList.append(item);
	}
}

/* --------------------------------------------------------------------- files */

interface LooseFile {
	name: string;
	bytes: Uint8Array;
}

const isZip = (bytes: Uint8Array): boolean => bytes[0] === 0x50 && bytes[1] === 0x4b;
const isPng = (bytes: Uint8Array): boolean => bytes[0] === 0x89 && bytes[1] === 0x50;

/** Reads a loose file as JSON, or `null` if it isn't JSON at all. */
function asJson(file: LooseFile): Record<string, unknown> | null {
	try {
		return JSON.parse(new TextDecoder().decode(file.bytes)) as Record<string, unknown>;
	} catch {
		return null;
	}
}

async function equipAsset(name: string, bytes: Uint8Array): Promise<void> {
	const cosmetic = await skinview3d.loadCosmeticAsset(viewer, bytes);
	if (cosmetic === null) {
		// There is only ever one cape; drop the entry the last one left behind.
		const previous = entries.findIndex(entry => entry.cosmetic === null);
		if (previous >= 0) {
			entries.splice(previous, 1);
		}
	}
	entries.push({ name, cosmetic });
	renderEquipped();
	log(
		cosmetic === null
			? `${name}: no geometry inside — worn as a cape`
			: `${name}: ${cosmetic.parts.map(part => part.target).join(" + ")}`
	);
}

/**
 * Equips the loose files of one unpacked bundle as a single cosmetic. Which file
 * is which comes from its contents, so downloads that lost their extension still
 * work.
 */
async function equipLooseFiles(files: Array<LooseFile>): Promise<void> {
	const geometry: Array<object> = [];
	let animation: object | undefined;
	let texture: LooseFile | undefined;

	for (const file of files) {
		if (isPng(file.bytes)) {
			texture ??= file;
			continue;
		}
		const json = asJson(file);
		if (json === null) {
			log(`${file.name}: not a zip, an image or JSON — ignored`, true);
		} else if ("minecraft:geometry" in json) {
			geometry.push(json);
		} else if ("animations" in json) {
			animation ??= json;
		} else {
			log(`${file.name}: JSON, but neither geometry nor an animation — ignored`, true);
		}
	}

	if (texture === undefined) {
		log("No texture among those files — a cosmetic needs its .png", true);
		return;
	}

	const name = files.map(file => file.name).join(", ");
	if (geometry.length === 0) {
		// Just an image: that is a cape, and the library will say so.
		await equipAsset(texture.name, texture.bytes);
		return;
	}

	const url = URL.createObjectURL(new Blob([texture.bytes as BlobPart], { type: "image/png" }));
	try {
		const cosmetic = await viewer.loadCosmetic({ geometry, texture: url, animation });
		entries.push({ name, cosmetic });
		renderEquipped();
		log(`${name}: ${cosmetic.parts.map(part => part.target).join(" + ")}`);
	} finally {
		URL.revokeObjectURL(url);
	}
}

async function handleFiles(files: Array<File>): Promise<void> {
	const loose: Array<LooseFile> = [];

	for (const file of files) {
		const bytes = new Uint8Array(await file.arrayBuffer());
		try {
			if (isZip(bytes)) {
				await equipAsset(file.name, bytes);
			} else {
				loose.push({ name: file.name, bytes });
			}
		} catch (error) {
			log(`${file.name}: ${error instanceof Error ? error.message : String(error)}`, true);
		}
	}

	if (loose.length > 0) {
		try {
			await equipLooseFiles(loose);
		} catch (error) {
			log(
				`${loose.map(file => file.name).join(", ")}: ${error instanceof Error ? error.message : String(error)}`,
				true
			);
		}
	}
}

/* ------------------------------------------------------------------- wiring */

const drop = element<HTMLDivElement>("drop");
const fileInput = element<HTMLInputElement>("files");

fileInput.addEventListener("change", () => {
	void handleFiles([...(fileInput.files ?? [])]).then(() => (fileInput.value = ""));
});

for (const type of ["dragenter", "dragover"]) {
	drop.addEventListener(type, event => {
		event.preventDefault();
		drop.classList.add("over");
	});
}
for (const type of ["dragleave", "drop"]) {
	drop.addEventListener(type, () => drop.classList.remove("over"));
}
drop.addEventListener("drop", event => {
	event.preventDefault();
	void handleFiles([...(event.dataTransfer?.files ?? [])]);
});

element<HTMLButtonElement>("clear").addEventListener("click", () => {
	viewer.clearCosmetics();
	viewer.resetCape();
	entries.length = 0;
	renderEquipped();
});

// The dev server proxies this to plus.polyfrost.org (see vite.config.ts), so an
// asset can be tried straight from its id without downloading it first.
element<HTMLButtonElement>("fetch-asset").addEventListener("click", () => {
	const input = element<HTMLInputElement>("asset-id");
	const id = input.value.trim();
	if (id === "") {
		return;
	}
	void (async () => {
		try {
			const response = await fetch(`/polyfrost/asset/${encodeURIComponent(id)}`);
			if (!response.ok) {
				throw new Error(`${response.status} ${response.statusText}`);
			}
			await equipAsset(`asset ${id}`, new Uint8Array(await response.arrayBuffer()));
			input.value = "";
		} catch (error) {
			log(`asset ${id}: ${error instanceof Error ? error.message : String(error)}`, true);
		}
	})();
});

/* -------------------------------------------------------------------- player */

const skinFile = element<HTMLInputElement>("skin-file");
skinFile.addEventListener("change", () => {
	const file = skinFile.files?.[0];
	if (!file) {
		return;
	}
	const url = URL.createObjectURL(file);
	void viewer.loadSkin(url)?.then(() => URL.revokeObjectURL(url));
	log(`skin: ${file.name}`);
});

const skinPreset = element<HTMLSelectElement>("skin-preset");
skinPreset.addEventListener("change", () => void viewer.loadSkin(skinPreset.value));

for (const radio of document.querySelectorAll<HTMLInputElement>('input[name="model"]')) {
	radio.addEventListener("change", () => {
		viewer.playerObject.skin.modelType = radio.value as ModelType;
	});
}

element<HTMLButtonElement>("reset-cape").addEventListener("click", () => viewer.resetCape());

/* --------------------------------------------------------------------- stage */

const animations: Record<string, () => skinview3d.PlayerAnimation | null> = {
	idle: () => new skinview3d.IdleAnimation(),
	walk: () => new skinview3d.WalkingAnimation(),
	run: () => new skinview3d.RunningAnimation(),
	fly: () => new skinview3d.FlyingAnimation(),
	wave: () => new skinview3d.WaveAnimation(),
	crouch: () => new skinview3d.CrouchAnimation(),
	swim: () => new skinview3d.SwimAnimation(),
	none: () => null,
};

const animationSelect = element<HTMLSelectElement>("animation");
animationSelect.addEventListener("change", () => {
	viewer.animation = animations[animationSelect.value]();
});

const rotateBox = element<HTMLInputElement>("rotate");
rotateBox.addEventListener("change", () => (viewer.autoRotate = rotateBox.checked));

const outerLayerBox = element<HTMLInputElement>("outer-layer");
outerLayerBox.addEventListener("change", () => viewer.playerObject.skin.setOuterLayerVisible(outerLayerBox.checked));

function face(degrees: number): void {
	viewer.autoRotate = false;
	rotateBox.checked = false;
	viewer.playerWrapper.rotation.y = (degrees * Math.PI) / 180;
}

element<HTMLButtonElement>("front").addEventListener("click", () => face(0));
element<HTMLButtonElement>("back").addEventListener("click", () => face(180));
element<HTMLButtonElement>("side").addEventListener("click", () => face(270));

renderEquipped();
log("Ready — drop a cosmetic bundle to equip it.");
