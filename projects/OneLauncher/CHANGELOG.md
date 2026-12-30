## 2.16.1 (2026-12-24)

### Fixes

- The back button now names the page it goes to after you go back
- Optional bundle mods you turned on now keep updating after an instance moves to a new Minecraft version, and mods the new version no longer includes are removed
- A mod you installed yourself now stays on until the newer version from a bundle has finished downloading
- Mod updates for your last played instance now download when OneClient opens, and slow downloads ask whether to wait or play
- Fixed the launcher sometimes using all of the memory on startup
- The OneClient mod no longer updates bundles itself in instances where the launcher already does

## 2.16.0 (2026-12-17)

### Features

- Dropping a skin PNG on the launcher opens Wardrobe -> Skins -> Add skin with the file filled in, instead of importing it as a resource pack.

### Fixes

- Fixed bundle mods missing after a slow first download
- Bundle updates no longer raise a loader version you picked
- Signed-out, offline and disconnected Poly+ chat states no longer send crash reports
- Offer Verify Files when the game reads a damaged class, and have it clear the remapped game jar cache
- Fixed garbled characters in the warning shown when disabling a needed mod
- Added duplicating instances in cluster settings
- Write a crash report when the launcher fails before logging starts
- The "Folder in use" button now says which instance is using the shared game folder
- Clicking beside an image in the mod gallery viewer closes it
- Pinned Mojang and Corretto Java 25 builds with known GC bugs are now replaced by a fixed build
- Start maximized now works on Linux X11 window managers
- Thread dump button on the Live Log
- Lowered the default game memory to 1.5 GB on machines with about 4 GB of RAM
- Show a confirmation dialog after uploading logs to mclo.gs
- Send the game version and loader with mod downloads from Modrinth
- The Java download from Mojang uses the same servers as the game files, so networks that block the legacy host no longer stop Java from installing
- Mods a .mrpack lists as .disabled are installed switched off instead of enabled
- Show native out of memory crashes as the PC running out of memory.
- Fixed the launcher not opening when the OPENSSL_ia32cap environment variable is set
- Find OSL modules on Modrinth when installing a missing mod
- The description on a playtime badge lines up with its title on scaled displays
- Replace a damaged cached copy when the same file is imported or downloaded again
- Retry version and asset metadata cut off mid-download instead of failing the launch
- Search installed mods by their author
- Stopped the launcher from retrying a failed sign-in renewal on every request, which got accounts rate limited until a restart
- The Play button on a theme card stays readable when the theme has a light accent color
- Overview badges can be translated, and the Sessions and Days played cards can take a unit
- Long mod names in the Updates available popup are cut off with an ellipsis instead of running over the buttons
- Outfits and Skins no longer leave an empty gap under the tabs
- Fixed a sign-in error after wearing or adding a skin by URL in the wardrobe
- Let the game save before Stop kills it on Windows

- Make curseforge blocked modpacks be downloadable manually.

## 2.15.1 (2026-12-17)

### Fixes

- Keep updating bundle mods after an instance moves to a new game version
- Bring back bundle mods removed from instances on a retired game version
- Keep a cluster's mods when its game version stops getting bundles

## 2.15.0 (2026-12-13)

### Features

- Added a CLI
- Added an Environment Variables setting, globally and per instance
- Versions can be sorted by Minecraft version, newest or oldest first

### Fixes

- Cap the live game log and make its size a setting
- Browse says "1 result" instead of "1 results" for a single match
- Fixed bundle updates switching off a mod you already run
- Capes with a glow layer show it in the wardrobe preview
- Clear foreign files from natives folders.
- Client and server filters now only show 'required' instead of 'optional'
- Turned off the Sync to Cloud toggle while cloud sync is not available yet
- The folder button on the cluster page header opens the instance's own folder, matching the Versions page row button, instead of the shared group folder that shared-cluster instances used to land in
- Ctrl+K and Cmd+K focus the search bar the same way Ctrl+F already did
- The crash dialog no longer blames a pack the game skipped, or the mod loader, for a crash
- Fixed the OneClient logo missing from the Discord status
- Added setting to not ask for switching accounts on cluster when trying to launch on different account then before
- Added GameMode and MangoHud toggles to the Minecraft settings on Linux
- Import resource packs and shaders from your Minecraft folder with the "From Minecraft" button
- Java downloads that publish a checksum resume after a dropped connection, and a failed Java download lets you pick another vendor or a folder instead of failing the launch
- Deleted Java installs and deleted instances no longer linger in the Java list or block removing Java
- Name the Java flag that stops the game starting.
- Show Syncing on the launch button during the startup sync
- Recent Minecraft versions now start on Linux Wayland sessions that have no X server (no DISPLAY set)
- A loader version you pick in instance settings is kept when you launch
- Show the pack.png and a plain name for local resource packs
- Launching stops with a clear error when a mod can't be put in the mods folder, instead of starting without it
- Name the file in content update notifications
- Onboarding mod cards keep their description off the file size and long titles stay inside the card
- Keep the shared logs links after the game closes
- Scroll long prompt bodies
- Copy and open-folder buttons on screenshot tiles.
- Tags on the instance details page truncate with an ellipsis instead of clipping when a pill runs out of row width
- The wardrobe preview faces front until you pick a cape, wings or a backpack

## 2.14.1 (2026-12-04)

### Fixes

- If you change your account in-game, it's also changed in launcher
- Bundles that fail to download retry in the background and show up without restarting the launcher
- Long mod names on mod cards now end with an ellipsis instead of spilling past the card
- The launcher no longer shows "No internet connection" on networks that block Cloudflare
- Fixed renamed copies of the same pack getting lost
- A damaged mod jar is re-downloaded before launch, and when one still crashes the game the crash dialog names it and offers Verify Files. When the launcher is offline it skips the download and says which file is damaged and that going online will repair it
- Added gift codes in wardrobe
- Install latest now picks releases
- A Java 25 build picked for a profile is only replaced by a fixed build from the same vendor, never by another vendor
- Custom JVM flags that need a newer Java than the one selected no longer stop the game from starting
- Added checking if the cluster you're launching has been used by other account and offering to use it
- Vanilla Minecraft 1.5.2 and older play sounds and keep their settings in the instance folder
- Added Litematica support in launcher
- Creating an instance from the migrate or invite flow no longer crashes the launcher
- The launcher re-downloads missing game assets before launch and explains when it cannot, instead of starting the game to a black screen
- Added overrides in modpacks browser
- The mod page sidebar now lists game versions newest first, so current versions are no longer hidden behind the "+N" pill
- Added a setting to use the shared resource packs and shaders in a custom instance
- The default memory now follows the computer's RAM again, so 8 GB machines that kept the old 4 GB default get 3 GB
- Fixed cluster launching with stale gpu choice
- The launcher UI uses Vulkan on Windows on ARM to fix a laggy menu

## 2.14.0 (2026-11-30)

### Features

- Added emoji search and full emoji browsing to the chat picker
- The wardrobe now supports nameplates, effects, tails and the new cosmetic bundles, and previews them on your player. Cosmetics that support it can be recolored
- Added a native Windows ARM64 build

### Fixes

- The "Account added" notification now follows the launcher language
- The AUR package now ships the desktop entry under the same name as the deb and rpm packages, so the running window matches it and the taskbar shows an icon
- Stability: the bisect tests no longer race each other for the ops mutex when run in parallel
- Access tokens in quoted command lines are censored again
- Clearing a search bar now keeps the cursor in it
- Clearing an instance's Java, game or hook command field now overrides the global value instead of inheriting it
- Translations can now reorder month and year headings
- The .deb package now pulls in the libdecor cairo plugin so Minecraft 26.3+ windows get a title bar on GNOME Wayland
- Built-in versions can be edited like instances: name, description, tags and background image
- Java 25 builds older than 25.0.5 are replaced with a newer one, since they have G1 bugs that corrupt the heap and crash the game
- The launch log no longer contains access tokens or secret environment values
- The System theme follows your desktop's dark mode on Linux
- Dropping in mods that the bundles already ship no longer crashes the launcher after pressing install
- The pages the browser shows during a Microsoft sign-in now follow the launcher language
- Fixed multiple lines in social input
- The crash dialog can now install OneConfig when a mod asks for it as `oneconfigv1`
- Saved sign in tokens can no longer be read by other users of the computer
- Resource packs and shaders copied into an instance folder now show up on the Textures and Shaders pages right away instead of after the next launch
- Links only open when they are valid and use an allowed scheme
- Scrolling over a popup on the Versions page no longer sends the page back to Home
- Showing hidden packages now stays on after searching or leaving the page
- Search bars have an X to clear them
- Ctrl/Cmd+, opens Settings, and Ctrl/Cmd+F or Ctrl/Cmd+L jumps to the search on screen
- Toggles no longer flash off when list rows scroll into view
- Discord Rich Presence now follows the launcher language
- Playtime and countdown durations now take their unit letters from the locale
- "Don't show again?" in the updates popup is now remembered when you press Cancel or close the popup, not only Proceed
- Launch requests that name a path instead of an instance are ignored
- Verify and repair now clears Fabric's cached mod jars, so a corrupt one no longer keeps crashing the game
- Automatic Java on Windows on ARM now uses native Java for Minecraft 1.21.2 and newer, and installs it when only an emulated x64 one is found
- Windows on ARM installs of the x64 launcher now update to the ARM64 build
- ZGC is no longer picked automatically on machines with fewer than 12 cores, matching Poly+

## 2.13.1 (2026-11-28)

### Fixes

- G1 now targets 50ms pauses and runs System.gc() concurrently instead of as a full GC
- Microsoft JDK installs no longer fail with a hash mismatch when Microsoft respins a build

## 2.13.0 (2026-11-26)

### Features

- Turning off a mod with a warning now waits a few seconds so the warning gets read first
- Imported instances can now turn on OneClient bundles from their settings

### Fixes

- Clean up compiler warnings and duplicated helpers
- Custom JVM args that pick a garbage collector no longer turn off compact object headers
- The mod copies prompt shows each copy's version so it's clear why one was skipped
- First launch now waits longer for bundle files so the game doesn't start with an empty mods folder
- Added jumping to lines in logs
- Resource packs you dropped into the packs folder by hand are no longer removed when their link is switched off
- Older Intel graphics without Windows 10 drivers can launch the game again
- 1.8.9 and other legacy versions now use the profile resolution
- Crashes inside the launcher are now written to the launcher log file
- Memory presets now stop at half of your computer's RAM
- Adding a mod that the bundles already ship no longer crashes the launcher when the copies prompt opens
- Checking a modpack's mods for updates now says they update with their modpack instead of looking for updates on their own
- Reinstalling a disabled mod now turns it back on
- Long tooltips are no longer cut off after two lines
- The version dropdown no longer lists the version that is already selected

## 2.12.1 (2026-11-23)

### Fixes

- Fix auto-hide functionality
- Picking categories now filters CurseForge search results
- Scrolling between Home and Versions with a macOS touchpad now settles when you lift your finger, instead of the fling dragging the page or scrolling the versions list
- Play streaks no longer break when a session's playtime couldn't be recorded, for example after a crash
- Redesigned the bundles step in onboarding
- Fixed the themes step in onboarding
- Text on artwork, screenshots, accent buttons and the instance sidebar now follows your theme's colours instead of staying blue on custom themes
- Brought back the Versions button in the navbar
- Make the window close to background instead of closing entirely. Default only on macOS
- With 8 GB or more of memory and ZGC, the game now gives unused memory back

## 2.12.0 (2026-11-22)

### Features

- Add Oracle GraalVM as a Java runtime option
- Configure settings with `ONECLIENT_SETTING_*` environment variables
- Redesigned the auto-scroll button in live log viewers
- Show previews for supported videos in mod descriptions.
- Added a toggle to switch bundles between the stable and nightly channels
- Add a Nix flake to package OneClient for NixOS
- Redesigned the Appearance picker in onboarding and settings with separate Style and Theme choices, live style previews, custom themes with dark and light variants, theme import and a parallax preview
- Warn when the launcher folder is inside OneDrive
- Reordered wardrobe elements and added zoom to the cosmetic preview

### Fixes

- Reduced memory allocations when redacting game logs
- Reduce launcher refreshes when Minecraft writes live logs
- Redesigned how bisect tool works
- Added bundle picker to the onboarding
- Deleting a bundled mod also removes its file from the instance
- Fix deleting bundle mods that were never installed
- Fixed emojis that were being sent from ingame to launcher, not showing in launcher
- Fix Windows on ARM not downloading an ARM JDK
- Home now scrolls straight down into your versions, replacing the separate Versions tab
- Reduced launcher background work when parallax is idle
- Improved the launcher info shown at the top of the game output log
- Warn before launching with Java 22 or newer on macOS 10.x
- Keep live game log search responsive as new lines arrive
- Redesigned migration in clusters (it was misleading)
- Fixed mod copies modal colliding with other modals, added "X" button
- Added outside click detection for screenshot viewer
- Special chats now show their cooldowns
- Removed url confirmation from update toast
- "View in folder" opens the instance's folder instead of the package cache
- Wait for the launcher to close before installing an update on Windows
- Added a setting to force the Windows integrated GPU window frame fix on or off

## 2.11.0 (2026-11-15)

### Features

- Added a Copy Mod Files instance setting for mods that don't work when linked from the shared cache

### Fixes

- Fixed Java runtimes installing corrupted when two installs overlap or the PC shuts down mid-install
- Bundle mods show in the All tab again after migrating an instance or unticking mods during onboarding
- Added a button in runtime row in cluster settings to navigate to java installation page
- Censored your computer username in game logs
- Fixed the launcher crashing when it regained focus with a chat open, and the game options editor showing an untranslated label
- Added checking single mods for updates (not bundled ones). You can also check couple mods by selecting them together
- Brought back colors on mod cards in cluster view
- Fixed an empty fabric_loader_dependencies.json stopping Fabric from starting
- Sped up mod downloads on slow or unstable connections by giving each file its own connection and splitting large files into parallel parts
- Added improve by oneclient option for modpacks imported from a file
- The launcher log now starts with the OneClient version
- Added ability to edit options.txt in launcher
- Added options (mods, textures and shaders) while exporting a cluster
- On 1.8.9, a bundled mod now takes over from an older copy you installed yourself
- Added ability to pick bundled mods in new instance creator
- Properly scale the launcher's menu bar icon on MacOS
- Revamped the share cluster dialog with options to exclude files and export playtime stats
- Fixed the share dialog settings list being squashed and the files dialog showing contradictory text when nothing is packed
- Fixed deleting an instance wiping resource packs and shaders still used by instances sharing its folder
- Added thread dump button in logs view
- Tooltips no longer pop back up over a dialog their button just opened
- Verify download checksums before replacing the existing file

## 2.10.2 (2026-11-12)

### Fixes

- Fixed dismissing a context menu also selecting the right-clicked item
- The selection outline no longer cuts through the badges on grid view cards
- Added migrating from a cluster to a new instance
- Fixed notifications staying open behind the social panel after clicking Open chat
- Added overrides option in browser
- Fixed wardrobe view not scaling up on maximized window
- Groups can be renamed, Special Chat recipients get a separate Special tab, and context menus have a drop shadow
- Fixed right click menus and dialogs in the social panel being drawn behind its contents
- Social menu now uses the paginated v1 friends, requests, blocked and groups endpoints
- Modpacks with partial ZIP64 extra fields no longer fail with "failed to parse a binary header"

## 2.10.1 (2026-11-11)

### Fixes

- Allowed special characters for naming clusters
- Fixed contrast on some components
- Fixed folders not being recognized as resourcepacks
- Added upload to mclogs button in crash UI
- Moved Sharing and Content to the 2nd and 3rd sections of cluster settings
- Changed the topbar design in social window

## 2.10.0 (2026-11-08)

### Features

- Added ability to add custom shared directories for clusters
- Added translations into the client
- Added a Help menu to the macOS menu bar
- Share instances with a code and sync them across your computers
- Added social and party features to the launcher
- The content list can be sorted by date added or by recently updated

- Themes match OneConfig and can be customised

### Fixes

- Fixed the launcher going black on Windows with AMD iGPUs
- Cached browser results no longer blink when switching pages
- The browser now has tabs for mods, textures, shaders, datapacks, and modpacks instead of a dropdown
- A bundle catalog with an archive that failed to download no longer gets published halfway
- A bundle's package now takes over from an older copy you installed yourself
- Adding a mod no longer reports a dependency as missing when a bundle already ships it, like Fabric Language Kotlin on 1.8.9
- Censored the signed-in username in the game log
- Fixed cosmetic previews in the wardrobe being off-center
- Every setup step now has a colorful illustration that matches the welcome screen
- The content list toolbar drops the Select button, and category tabs no longer have a scrollbar drawn over them
- Open the game output log by default on the logs page
- Added "Disable anyway" when trying to disable a dependency, it only disables the dependency without disabling all of its mods
- Added an option in launcher settings to not show live log when lauching a cluster
- The duplicate mods sheet marks which copy is Loaded, dims the Skipped ones, and shows the date and time each was added
- Package galleries show small previews right away and no longer download the same image twice, and screenshot thumbnails stay loaded when coming back to the page
- Fix the Flatpak publish workflow failing to upload the bundle to the release
- Update Freya to 0.5.0
- Launch the game with a UTF-8 locale on Linux so non-ASCII text and paths work regardless of the system locale
- Fixed the opengl/vulkan dropdown overriding the graphic backend picked in game, it now reads and writes options.txt directly
- The Minecraft theme's pixel icons are redrawn by hand so they line up and stay symmetrical
- Fixed horizontal scrollbar in logs view being hard to click
- Show native JVM crash logs (hs_err_pid) under crash reports
- When users tries to download new java runtime, the jdk's he already has are flagged as "Installed"
- Updates no longer bring back a desktop shortcut you deleted on Windows
- Added a language picker to onboarding and the settings, listing the community translations
- The launcher stays responsive while it checks game files before a launch
- Fixed folders opening in a terminal and Minecraft failing to open folders from the AppImage on Linux
- The Linux tray icon no longer needs GTK or libappindicator
- Fixed loader update modal button order
- Fixed long log names overlapping the dropdown arrow
- Added manual update button in cluster settings
- Added option to truncate the log it the middle if user wants to export it to mclogs, as well as keeping just the beginning
- A mod that is installed both from a bundle and as your own copy now shows as one entry, with a "copies" button to manage each copy separately
- The Minecraft themes use pixel-art icons, and custom themes can turn them on in the theme editor
- Made small text larger in the Minecraft themes
- The Minecraft theme centres its text properly, spaces icons in buttons evenly, and uses a pixel-art logo with the name in the bold Minecraft font
- Added mojang as a jdk provider
- Added new cluster picker instead of dropdowns
- Removed radio buttons from category rows in new instance creator
- Setup now has an Appearance step where you can pick a theme, and theme cards show their names
- The setup screens show the OneClient logo icon next to the name again
- Cleared the window to opaque black instead of transparent
- Added Ctrl+Shift+O (Cmd+Shift+O on macOS) to open the logs folder
- Package names and icons show from the local cache right away instead of waiting on Modrinth and CurseForge
- The Minecraft theme's Appearance icon is now a recognisable paintbrush
- Minecraft-theme pixel icons stay crisp at fractional display scaling like 125%
- Made polyplus 'turn off' warning show only once, if a player still disables it
- Prerelease versions now sort below their release when checking dependency ranges
- Added server and client side filters for mods in browser
- Reset only the settings that fail to parse instead of the whole file
- Minecraft taking too long to close is now explained instead of shown as an unknown crash
- Lists no longer re-render on every frame of a page or tab transition
- Scrolling with a mouse wheel is now smooth everywhere in the launcher
- Social and party views now follow the active theme's corners, text size and icons
- Social sidebar now uses the same popup chrome and backdrop as the control center
- Saving a custom theme no longer pauses the launcher while the file is written
- Every light/dark theme pair now gets its own System option, theme cards have a menu to duplicate, export, and delete custom themes, and the control center has a dark mode toggle
- Instance sharing and cloud sync screens can be translated
- Fixed mods published on CurseForge being flagged as unpublished when importing a modpack
- Added version and loader info when exporting the clusters list of mods
- Added version + loader info on home page for OneClient clusters
- Fixed wardrobe card border hidden behind the bottom button
- Fixed the wardrobe crashing when switching between sections
- Show a loading spinner on the wardrobe page and fade it in once loaded
- Right-clicking a wardrobe item opens its menu
- Fix changing your skin from the wardrobe, which Minecraft had started rejecting with a sign-in error
- Added warning when user is about to import a modpack/cluster that shows if there are any mods not published by Modrinth/CurseForge
- The first setup screen now greets you with a simple animated welcome, and the rest of the screen fades in after it

## 2.9.0 (2026-10-25)

### Features

- Added themes
- Dedicated-folder clusters now keep their own resource packs and shaders instead of sharing the global ones
- Fabric Loader now auto updates on OneClient clusters and asks before updating custom and modpack clusters
- Added a Flatpak bundle to every release
- Added minecraft crash handling in launcher
- Added an ability to export your OneClient clusters, compatible with other launchers too
- Added syncing up dedicated clusters with shared directory data (settings, worlds, config etc.)
- Added thanos mod for troubleshotting cluster mods (binary search)
- Added the Wardrobe, where you can equip Poly+ cosmetics, change your Minecraft cape, save outfits and skins, and buy cosmetics
- The wardrobe preview shows Poly+ cosmetics and plays emotes on a new 3D player renderer
- The wardrobe lets you pick the particle color of your aura, and the 3D preview shows it

- Clusters can import modpacks

- Added importing instances from other launchers, such as: Modrinth App and Prism Launcher

### Fixes

- Added organizations showing up in mods pages in browser
- Fixed the browser replaying its page animation and losing the picked cluster when switching cluster or type
- Bundle updates download the largest files first so they finish sooner
- Fixed launching with half-updated bundle mods: bundle content is now fully downloaded before any of it is swapped in, so a failed or offline download keeps the current mods and still launches, and a failure while swapping is retried once and stops the launch if it still fails
- Added warning when a user is trying to install a different version of already bundled mod
- Added a "Deleted" tab in mods list, where deleted bundled mods are stored
- Game logs also hide the session ID Minecraft prints on startup
- Added changelog button for mods in the update modal
- Added dependency checking when turning off a mod
- The create dialog shows the Java version a game version actually launches with
- Disabled ability to search CurseForge on Orinthe clusters (CurseForge doesn't provide Orinthe compatible mods)
- Fixed mods auto enabling (after being disabled) when added from declined bundles (eg. skyblock bundle)
- Switching an instance to a dedicated folder offers to bring its shared worlds and settings along
- Added option to choose from dedicated and shared dir while creating OneClient cluster instance
- Fixed a test that depended on JSON key order
- Fixed too long names overflowing in the drag and drop window
- Added `ONECLIENT_DISABLE_JAVA_AUTOINSTALL` and `ONECLIENT_LAUNCHER_EXE` environment overrides for packagers
- Added ability to export clusters list of mods to clipboard
- Fixed filters resetting when you change a tab in cluster view
- Stopping a game from the launcher lets it save and close before forcing it to quit on macOS and Linux
- Added hidden packages filter turning on when user searches packages thru searchbar,
- Fixed a black bar at the top and offset content on Windows with Intel integrated graphics
- Fixed resource packs and shaders edited in the file explorer being overwritten with the original on launch
- Fixed opening folders and links in external programs on Linux
- Added ctrl + f shortcut for focusing the searchbar in logs and live log views
- Fixed sort by not applying to OneClient versions in the instance list
- Added open link button for new OneClient version toasts
- Added a button for opening logs from launcher
- Added a dropdown for opengl/vulkan graphic backend in cluster with version 26.2 and above
- Added a Select button to the content list for enabling, disabling or deleting several items at once
- Fixed the color picker and dropdowns opening outside the window on high-DPI displays
- Changed the order of settings in cluster settings
- Desktop shortcuts for modpack clusters now use the modpack's icon
- Fixed text wrapping up weirdly in the new instance creator
- Added the native shadow, border and rounded corners to the window on Windows

- Added a cluster reset button, that resets cluster back to it's factory settings: mods, config, packages.

- Keep Microsoft accounts signed in across token renewals

## 2.8.0 (2026-10-09)

### Features

- Added safe multiple minecraft instances launching, only dedicated clusters tho

### Fixes

- Added better informations about errors from mclogs.
- Added status bar showing up if a player is logged out or he has a stale refresh token
- Added a filter for choosing modpack loaders
- SkyBlock content installed without asking is removed from 26.3 clusters once, and turning an optional bundle down removes its mods
- Fixed shield.io badges not rendering properly in markdown viewers

## 2.7.0 (2026-10-05)

### Features

- Code blocks are selectable, and the open link confirmation has a copy button
- Game settings have a Game Arguments field for passing extra arguments to Minecraft, globally or per cluster
- Game logs hide account tokens, and the game output starts with the launch command ready to paste into a terminal
- GitHub hosted mods have a "View in browser" option that opens their repository
- The changelog page now shows each GitHub release's notes
- The mods folder now syncs with the launcher: jars added, renamed or replaced by hand show up in the Mods list, and jars deleted by hand are switched off instead of being put back

- Choose which GPU the game renders on

### Fixes

- Icons show on Linux systems with a comma decimal locale
- The "Uploaded to mclo.gs" notification no longer repeats when switching back to the Logs tab
- Open folder and open in browser work again on Linux
- Optional bundles are now offered before the first launch of every new version instead of being installed or skipped silently
- System information in the settings sidebar shows a tooltip explaining it can be clicked to copy
