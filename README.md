# Core Wars — 26.3 preview source

This repository contains an early, incomplete Minecraft Java 26.3 project. It now has a vanilla datapack prototype, a generated Java-26.3-format world-save package, and a **Fabric mod source scaffold** with two registered custom item IDs, artwork, a K-key screen, and host-side `/corewars` commands.

## Releases and packages

- GitHub prerelease: https://github.com/Waldas1981/idk.minecraftCorewars/releases/tag/v0.2.0-preview.1
- World ZIP: `Core-Wars-World-26.3.zip`
- Full source/project ZIP: `Core-Wars-Complete.zip`
- Datapack ZIP: `Core-Wars-Data-Pack.zip`

The world uses the 26.3 split save layout and enables the datapack. The world generator creates normal terrain when first opened; the arena is built using `/function corewars:arena` and is not prebuilt as saved chunks.

## Fabric mod source

`Core-Wars-Complete/Source-Code/CoreWarsMod/` contains Gradle/Fabric source, custom item textures/models, and the in-game UI. It targets Minecraft 26.3 / Java 25 / Fabric. **It has not been compiled and no JAR is included.** This environment has no installed system Java/Gradle runtime and no Minecraft client. See the mod README for build commands and exact dependencies. Host and joining clients must all install the same Fabric mod and Fabric API; the vanilla datapack alone cannot provide client UI or custom registered items.

Current source-only features: K-key menu; `/corewars help`, team selection, start/stop, shop, item buys, match status, and team-checked core-health commands; two registered items, Void Reaper and Core Breaker, with original textures and attack callbacks; server scoreboard coin balances and purchases. Core health damage still uses a custom command, and match state is in-memory. These are not the requested fully featured game.

## Datapack prototype

Copy `Core-Wars-Complete/Data-Pack` into a Java 26.3 world's `datapacks` folder and `/reload`. It can build a bounded arena, set teams, run a preparation/timer state, and expose function-command controls. The function-built arena overwrites blocks x/z -32..32 at y=63..72 without rollback—use a cleared test world. Read `Core-Wars-Complete/Data-Pack` and the world README before use.

## Validation and gaps

NBT files were parsed against a vanilla-26.3 save-layout fixture, required datapack references checked, image dimensions checked, Java source syntax parsed, resource JSON parsed, and ZIP integrity checked. **Neither world nor mod has been opened/built in Minecraft; no game-side or multiplayer testing has been done.** Therefore no guarantee of bug-free loading is claimed.

Still outstanding: compiled/tested mod JAR, robust entity-based core combat, persistent full match state/statistics, complete progression/economy, large functional item roster, classes/abilities, bosses/events, black market, recipes, traps, bounties, replay, finished lobby/training build, resource pack/SFX, performance profiling, and acceptance tests. The world is not the complete world originally requested.
