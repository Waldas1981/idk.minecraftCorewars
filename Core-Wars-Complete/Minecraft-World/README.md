# Core Wars Arena — Java 26.3 save container

`CoreWars-Arena/` is a generated Java world-save folder with a gzip-NBT `level.dat`, 26.3 data version 5023, normal overworld/nether/end generators, and the Core Wars datapack enabled under `datapacks/corewars`. Minecraft generates terrain/chunks when first opened; the arena itself is currently created by `/function corewars:arena`, not prebuilt as chunk data. The lobby/training facilities are not included.

Install by extracting the `CoreWars-Arena` directory into `.minecraft/saves/` and open it with Java 26.3. It is configured Creative with commands enabled. Back it up before use. Run `/reload`, `/function corewars:help`, then use the documented match setup. The arena function overwrites x/z -32..32 at y=63..72 and has no restoration.

This save container was generated and its NBT was parsed back successfully, but it has **not** been opened in Minecraft. Treat it as an unvalidated preview, not a guaranteed working world. If it fails to open, create a new 26.3 world and copy the bundled datapack to its `datapacks` folder.
