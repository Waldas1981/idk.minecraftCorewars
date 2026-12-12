# Core Wars — Minecraft Java 26.3 preview

This repository has a **compiled Fabric mod milestone**, a datapack prototype, and a Java 26.3 world-save package. This is still a preview, not the full feature-complete game originally requested.

## GitHub release downloads

[Core Wars 0.2 Preview Release](https://github.com/Waldas1981/idk.minecraftCorewars/releases/tag/v0.2.0-preview.1)

- `corewars-0.1.0.jar` — compiled Fabric mod for Minecraft 26.3.
- `corewars-0.1.0-sources.jar` — mod source JAR.
- `Core-Wars-World-26.3.zip` — Java 26.3 save with the datapack enabled.
- `Core-Wars-Data-Pack.zip` — standalone datapack.
- `Core-Wars-Complete.zip` — source and project package.

## Mod installation

Use Minecraft Java 26.3 with Fabric Loader 0.20.1 or compatible and Fabric API 0.166.2+26.3. Put `corewars-0.1.0.jar` and Fabric API into `.minecraft/mods` on the host **and each joining player's client**. The mod adds client-side UI and custom registered items, so vanilla clients cannot render/run those features. A LAN/integrated host remains authoritative; no dedicated server is required.

Press **K** in-world for the mod menu. Commands: `/corewars help`, `/corewars team red|blue`, `/corewars start`, `/corewars stop`, `/corewars shop`, `/corewars buy void_reaper`, `/corewars buy core_breaker`, `/corewars stats`, and `/corewars core red|blue <damage>`. `/corewars start/stop` are host/admin commands. The two registered items have original pixel textures/models and attack callbacks; the Reaper lifesteals, and Core Breaker adds melee damage. Coins use scoreboard persistence and purchase charging is server-side.

The mod JAR was built successfully in GitHub Actions with JDK 25, Gradle 9.6.0 and Fabric Loom 1.17.21. **It has not been launched in Minecraft or multiplayer-tested.** The mod's core health damage is still command-driven, and the timer/core match state is in-memory.

## World and datapack

The world save follows the Java 26.3 split-save layout based on a vanilla 26.3 fixture: 26.3 `level.dat`, matching backup, split metadata, dimension storage directories, player folders, icon, and enabled datapack. NBT structure and ZIP archives were statically checked; **the world has not been opened in Minecraft**. New chunks generate normally when Minecraft opens it. Run `/function corewars:arena` to build the bounded starter arena; it is not prebuilt into chunk data. Read the included world README and back up before use.

The datapack-only mode has function commands under `/function corewars:…`. If using the mod, use the `/corewars …` commands and K menu instead. Mod installation is required on all clients for the UI and custom item registry.

## What is incomplete

The UI is a starter menu, the shop has two real mod items, and only basic team/match/core commands exist. The full roster, physical destructible cores, broad custom-item catalogue, eight complete classes, abilities, bosses, secret crafting, rotating black market, random events, structures/traps, progression, bounties, replays, complete lobby/training build, custom sounds/animations, and full acceptance testing remain outstanding. Do not treat this preview as the finished game or as verified bug-free.
