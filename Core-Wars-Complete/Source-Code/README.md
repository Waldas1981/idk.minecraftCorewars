# Source and world build

The datapack `.mcfunction`/JSON files and `create_world.py` are source for the current prototype. Rebuild the supplied Java 26.3 world with:

```sh
python -m pip install -r requirements.txt
python create_world.py
```

This reads the bundled vanilla 26.3 save-layout fixture under `World-Template-26.3`, changes the world to a normal Overworld seed and Core Wars settings, installs the datapack, then creates the world icon. The fixture license and asset attribution are included. The script doesn't run Minecraft and cannot certify a clean game launch.

No Java client mod source, Gradle project, loader dependencies or compiled mod JAR exists yet.
