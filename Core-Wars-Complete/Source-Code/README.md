# Source and build status

- `CoreWarsMod/` contains the Fabric 26.3 mod source: registered custom items/art, a K-key client menu, and host-side commands. **CI successfully builds its JAR.** Download the compiled `corewars-0.1.0.jar` from the GitHub release. It has not yet been started in Minecraft.
- `.mcfunction`/JSON files under `../Data-Pack/` are the separate vanilla datapack prototype source.
- `create_world.py` and `World-Template-26.3/` reproduce the generated Java 26.3 save folder. See `requirements.txt` for its Python build dependencies.

For multiplayer, install the mod JAR and matching Fabric API on host and all joining clients. The datapack alone supports vanilla clients, but not custom mod items or client UI.
