# Source and build status

- `CoreWarsMod/` contains the Fabric 26.3 mod source scaffold: custom registry items/art, a K-key client menu, and host-side commands. See its README. It is source only; no compiled JAR exists yet and it has not been compiled or run.
- `.mcfunction`/JSON files under `../Data-Pack/` are the vanilla datapack source.
- `create_world.py` and `World-Template-26.3/` reproduce the generated Java 26.3 save folder. See `requirements.txt` for its Python build dependencies.

The code environment has no system Java or Gradle runtime and cannot currently produce/test the required mod JAR. Minecraft launch and multiplayer validation are also not done.
