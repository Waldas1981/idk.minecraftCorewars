# Core Wars Fabric Mod source (26.3)

This is a new **source implementation** for a Java 25 / Minecraft Java 26.3 Fabric mod. It includes two registry-backed item IDs with original art/model resources, a K-key client screen, and host-side `/corewars` Brigadier commands. This is **not a built or verified JAR**: no Java compiler/Gradle distribution or Minecraft runtime is installed in the coding environment, and the source has not been compiled or launched.

## Current implementation

- `K` opens the in-world menu. It offers team selection, start, shop, status, and direct buy buttons.
- Server commands: `/corewars help`, `team red|blue`, `start`, `stop`, `shop`, `buy void_reaper`, `buy core_breaker`, `stats`, and `core red|blue <damage>`.
- Server scoreboard holds coins and grants a one-time 100-coin join balance. Purchases are server-side and charged before the item is placed in the player's inventory.
- Void Reaper and Core Breaker are actual registered item IDs with custom pixel textures/models. Attacks add server-side bonus damage; Void Reaper also heals the wielder. The match/core state is currently in memory and core damage still comes from the mod command, not hit detection against a rendered core entity.
- Menu commands are sent to the logical server; client and host both need this mod. This is not host-only for vanilla joiners because it registers custom item IDs and a client screen.

## Build

Requires **JDK 25**, **Gradle 9.6+**, network access to Fabric/Mojang dependency repositories, Fabric Loader 0.20.1, and Fabric API 0.166.2+26.3. In this directory, run:

```sh
gradle build
```

The output should be under `build/libs/`. It has not been built here; dependency versions or 26.3 API signatures may need adjustments during a real Gradle compile. Do not install as a finished mod until compilation and a client + integrated-server test pass.

For multiplayer, install the same mod version and required Fabric API on the host and every joining client. It does not require a dedicated server; a LAN/integrated host runs the authoritative commands and coin purchases.
