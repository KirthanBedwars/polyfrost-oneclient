# Polyfrost × OneClient — Everything in One Repository

A single-repository snapshot of **everything Polyfrost has published under their GitHub organization**, centred on OneClient: the client mod bundle manager, the OneClient launcher, all of their Minecraft mods, the libraries those mods are built on, plus their backends, websites, bots, build tooling, design assets, data, documentation, and archived experiments.

- **Source:** [github.com/Polyfrost](https://github.com/Polyfrost) (all public repositories)
- **Snapshot date:** 2026-12-30
- **Layout:** every repository lives at [`projects/<repo-name>/`](projects)
- **Scope:** 149 repositories (the other 2 repositories in the organization are empty and listed in [`skipped.json`](skipped.json))
- **Index:** [`MANIFEST.md`](MANIFEST.md) (human-readable) and [`manifest.json`](manifest.json) (machine-readable), with upstream URL, default branch, exact commit SHA, language, and size for each project.
- **Agent rules:** [`AGENTS.md`](AGENTS.md) — instructions for AI agents working here, including not researching OneClient outside this repository.

> This is an unofficial community snapshot and is not affiliated with or endorsed by Polyfrost. Every project remains the work of its respective authors.

## What's inside

**OneClient & the client stack**

- [OneClient](projects/OneClient) — keeps OneClient mod bundles installed, updated and configured from inside the game
- [OneLauncher](projects/OneLauncher) — the OneClient launcher
- [PolyPlus](projects/PolyPlus), [REDACTION](projects/REDACTION), [PolyHelper](projects/PolyHelper), [PolyHelperV2](projects/PolyHelperV2), [plusrenderer](projects/plusrenderer)
- [plus-backend](projects/plus-backend), [plus-website](projects/plus-website), [plus-admin-dashboard](projects/plus-admin-dashboard), [backend](projects/backend), [server-API](projects/Server-API), [interfrost-workers](projects/interfrost-workers), [DataStorageV2](projects/DataStorageV2)

**Polyfrost mods**

- HUD & visuals: [EvergreenHUD](projects/EvergreenHUD), [VanillaHUD](projects/VanillaHUD), [PolyBlur](projects/PolyBlur), [PolyCrosshair](projects/PolyCrosshair), [PolyHitbox](projects/PolyHitbox), [PolyNametag](projects/PolyNametag), [GlintColorizer](projects/GlintColorizer), [ColorSaturation](projects/ColorSaturation), [DamageTint](projects/DamageTint), [TeamColors](projects/TeamColors), [View-Model](projects/View-Model), [BehindYouV3](projects/BehindYouV3), [PolyFullBright](projects/PolyFullBright)
- Animations, particles & sound: [OverflowAnimationsV2](projects/OverflowAnimationsV2), [OverflowParticles](projects/OverflowParticles), [SoundTweaks](projects/SoundTweaks), [LegacySkinLayers](projects/LegacySkinLayers)
- Chat & utility: [Chatting](projects/Chatting), [ChatTweaks](projects/ChatTweaks), [PolyTime](projects/PolyTime), [PolyWeather](projects/PolyWeather), [PolyZoom](projects/PolyZoom), [PolySprint](projects/PolySprint), [SmartSearch](projects/SmartSearch), [AutoText](projects/AutoText), [CrashPatch](projects/CrashPatch), [NickHider](projects/NickHider), [PackManager](projects/PackManager), [PolyDebug](projects/PolyDebug), [PolyReflex](projects/PolyReflex)
- Performance & legacy: [Polydium](projects/Polydium), [Polydium-Legacy](projects/Polydium-Legacy), [Legacy-Starlight](projects/Legacy-Starlight), [ForgeCompat](projects/ForgeCompat), [pylon](projects/pylon), [Sodium](projects/sodium), [spark](projects/spark), [PackManager](projects/PackManager)
- Capture & creation: [Keyframe](projects/Keyframe)

**Libraries & tooling**

- [OneConfig](projects/OneConfig), [OneConfigLoader](projects/OneConfigLoader), [OneConfig-Documentation](projects/OneConfig-Documentation), [OneConfigExampleMod](projects/OneConfigExampleMod), [PolyCompose](projects/PolyCompose), [UniversalCraft](projects/UniversalCraft), [PolyMixin](projects/PolyMixin), [PolyIO](projects/PolyIO), [SkyblockAPI](projects/SkyblockAPI), [polyfrost-gradle](projects/polyfrost-gradle), [polyfrost-gradle-toolkit](projects/polyfrost-gradle-toolkit), [Branding](projects/Branding), [polyfrost-design-system](projects/polyfrost-design-system)

**Archived projects, experiments, bots, legal & data**

All 58 archived repositories from the Polyfrost organization are included as well (for example Hytils-Reborn, PolyPatcher, DataStorage, CrosshairV2, Elementa, Blossom and others), along with the bots, websites, legal documents, crash data and older experiments. See the full table in [`MANIFEST.md`](MANIFEST.md).

## How this snapshot was made

1. Enumerated every repository in the Polyfrost GitHub organization (active and archived).
2. Took a shallow, single-branch clone of each repository's default branch (git LFS files not fetched).
3. Removed each nested `.git` directory and placed the source at `projects/<repo-name>/`.
4. Recorded the upstream URL, exact commit SHA and metadata in `manifest.json` / `MANIFEST.md`.
5. Committed the result as one repository.

## Important notes

- **Licenses:** license files were stripped from this snapshot on request. Removing them does not change copyright ownership or any upstream license terms, which still apply to the code; check each project's upstream repository via the links in `MANIFEST.md`.
- **Forks:** third-party projects that Polyfrost forked and maintained (for example Sodium, Freya, Skia, Skiko, FreeType, Spark, SkinView3D, UniversalCraft, PolyMixin, PolyPatcher, VintageFix and others) are included too, with their upstream attribution intact.
- **What may be missing:** repositories that contain files larger than GitHub's 100 MB limit or that failed to clone are listed in [`skipped.json`](skipped.json) (if that file is present).
- **This is a snapshot, not a build system.** The ~150 projects span many different Minecraft versions, Gradle setups, services and languages, so they are grouped in one repository rather than merged into a single build. Build each project from its own folder, as you would from its upstream repository.
