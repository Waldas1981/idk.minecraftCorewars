# Core Wars Fabric mod (26.3)

A Fabric mod for Minecraft Java 26.3. The source and compiled JAR are attached to the GitHub prerelease. CI compiled the mod with JDK 25, Gradle 9.6.0, Loom 1.17.21, Fabric Loader 0.20.1 and Fabric API 0.166.2+26.3. **The JAR has not been launched in a Minecraft client or multiplayer session.**

## Install

1. Install Fabric Loader 0.20.1 (or compatible) for Minecraft Java 26.3.
2. Download the `corewars-0.1.0.jar` asset from the Core Wars release. Install Fabric API 0.166.2+26.3 as well.
3. Put both JARs into `.minecraft/mods` on the host **and every joining player's client**. The mod registers custom item IDs and a client screen, so vanilla/unmodded clients cannot receive the experience. No dedicated server is required: a LAN/integrated host runs the authoritative logic.
4. Start the Fabric 26.3 profile. Press **K** in-world to open the Core Wars screen.

## Mod functions

- Custom registered item IDs `corewars:void_reaper` and `corewars:core_breaker`; custom item textures and item models; both can be purchased through `/corewars shop` or granted with `/give @s corewars:void_reaper` and `/give @s corewars:core_breaker`.
- Host-authoritative custom commands: `/corewars help`, `/corewars team red`, `/corewars team blue`, `/corewars start`, `/corewars stop`, `/corewars shop`, `/corewars buy void_reaper`, `/corewars buy core_breaker`, `/corewars stats`, `/corewars core red <damage>`, `/corewars core blue <damage>`.
- One-time 100-coin wallet per player, persisted using the world scoreboard; purchases deduct coins on the server before delivering an item.
- Void Reaper does bonus attack damage and heals its user on a landed hit. Core Breaker deals bonus melee damage. Match setup has a 60-second protection phase and 10-minute timer; team-checked core HP and match commands are registered by the mod.

## Current limits

This is a first mod milestone, not the complete game. The screen is a small functional hub, not the full animated shop/class/upgrade UI. Only two custom items are implemented. Core damage uses the mod's `/corewars core …` command rather than attacks against a custom physical core. Match timers and core state are in-memory and reset if the server restarts; match history, payouts, class/ability progression, boss system, events, persistent core entities, and the wider requested content remain outstanding. Compile passed on GitHub Actions; in-game and multiplayer testing remain outstanding.
