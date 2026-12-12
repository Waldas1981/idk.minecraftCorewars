# Core Wars Arena — Minecraft Java 26.3 save

`CoreWars-Arena/` now follows the **vanilla Java 26.3 save layout** instead of the older 1.21-style layout. It contains a version-5023 `level.dat`, matching `level.dat_old`, the split `data/minecraft/*.dat` saved-world metadata (game rules, weather, clocks, world generation, etc.), `dimensions/minecraft/{overworld,the_nether,the_end}/...`, `players/{data,stats,advancements}`, enabled datapack, and original 64x64 world icon. The schema seed files were copied/adapted from the documented vanilla-26.3-generated fixture credited/licensed in `Asset-Credits` and `Source-Code/World-Template-26.3/LICENSE`.

The fixture's superflat chunk files were intentionally removed; the world uses ordinary Overworld generation and Minecraft creates its own region/entity/POI chunks on first open. This avoids handing out a fabricated or generator-mismatched region file. Empty storage folders are marked with `.keep`; those markers are harmless and Minecraft writes its region files when it saves.

## Install

1. Extract `CoreWars-Arena` into `.minecraft/saves/`.
2. Open with Minecraft Java **26.3**. Keep a backup before first load.
3. The world is Creative, commands enabled, difficulty normal, keep-inventory enabled, daylight/weather cycles paused, and datapack `file/corewars` enabled in world metadata.
4. Run `/reload`, `/function corewars:help`. Run `/function corewars:arena` to construct the bounded starter field, then assign teams, choose a class, and start.

**Important:** this save has not been opened by a Minecraft client/server in this workspace. NBT files were parsed and cross-checked against a real vanilla-26.3-format fixture, and ZIP integrity was checked. Only Minecraft can prove a clean open; I do not claim corruption-free until that launch is verified. The arena is function-built on demand, not prebuilt in chunks. This remains a prototype and does not include the requested client mod/UI or full game systems.

`session.lock` is deliberately not bundled: it is a transient exclusive lock created and held by Minecraft while a save is open, not reusable world content. `level.dat_old` is included as a valid initial metadata backup.
