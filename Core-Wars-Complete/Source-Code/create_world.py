"""Build a Java 26.3 save from a vanilla-26.3-authored save-layout template.

Requires: pip install -r requirements.txt (nbtlib only). This creates empty, valid
region/entity directories; Minecraft generates chunks on first load. It does NOT
simulate Minecraft itself, so a real client/server open remains necessary before
calling the archive verified.
"""
from pathlib import Path
import shutil
import time
import nbtlib
from nbtlib import tag

ROOT = Path(__file__).resolve().parents[1]
TEMPLATE = Path(__file__).resolve().parent / "World-Template-26.3"
WORLD = ROOT / "Minecraft-World" / "CoreWars-Arena"
PACK = ROOT / "Data-Pack"
if WORLD.exists():
    shutil.rmtree(WORLD)
shutil.copytree(TEMPLATE, WORLD, ignore=shutil.ignore_patterns("LICENSE"))

# Install the actual datapack in the save and configure the save-level enable list.
shutil.copytree(PACK, WORLD / "datapacks" / "corewars", dirs_exist_ok=True)

# level.dat follows the current 26.3 split-save structure from a vanilla-created fixture.
level_path = WORLD / "level.dat"
level = nbtlib.load(level_path)
data = level["Data"]
data["LevelName"] = tag.String("Core Wars Arena")
data["LastPlayed"] = tag.Long(int(time.time() * 1000))
data["GameType"] = tag.Int(1)
data["allowCommands"] = tag.Byte(1)
data["initialized"] = tag.Byte(1)
data["WasModded"] = tag.Byte(0)
data["DataVersion"] = tag.Int(5023)
data["Version"]["Id"] = tag.Int(5023)
data["Version"]["Name"] = tag.String("26.3")
data["Version"]["Series"] = tag.String("main")
data["Version"]["Snapshot"] = tag.Byte(0)
data["version_history"] = tag.List[tag.Int]([tag.Int(5023)])
data["difficulty_settings"]["difficulty"] = tag.String("normal")
data["difficulty_settings"]["hardcore"] = tag.Byte(0)
data["difficulty_settings"]["locked"] = tag.Byte(0)
data["spawn"]["dimension"] = tag.String("minecraft:overworld")
data["spawn"]["pos"] = tag.IntArray([tag.Int(0), tag.Int(100), tag.Int(0)])
data["spawn"]["yaw"] = tag.Float(0)
data["spawn"]["pitch"] = tag.Float(0)
enabled = list(data["DataPacks"]["Enabled"])
if tag.String("file/corewars") not in enabled:
    enabled.append(tag.String("file/corewars"))
data["DataPacks"]["Enabled"] = tag.List[tag.String](enabled)
level.save(level_path, gzipped=True)
# 26.3 vanilla normally creates this backup after a save; make a valid initial backup too.
shutil.copy2(level_path, WORLD / "level.dat_old")

# Vanilla 26.3 stores game rules, world clocks, weather and worldgen separately.
game_rules_path = WORLD / "data/minecraft/game_rules.dat"
rules_file = nbtlib.load(game_rules_path)
rules = rules_file["data"]
for key, val in {
    "minecraft:keep_inventory": tag.Byte(1),
    "minecraft:advance_time": tag.Byte(0),
    "minecraft:advance_weather": tag.Byte(0),
    "minecraft:mob_griefing": tag.Byte(0),
    "minecraft:immediate_respawn": tag.Byte(1),
    "minecraft:command_block_output": tag.Byte(0),
}.items():
    rules[key] = val
rules_file.save(game_rules_path, gzipped=True)

# Retain the authentic 26.3 saved-data format, but use ordinary seeded Overworld terrain.
worldgen_path = WORLD / "data/minecraft/world_gen_settings.dat"
wg_file = nbtlib.load(worldgen_path)
wg = wg_file["data"]
wg["seed"] = tag.Long(26032603)
wg["bonus_chest"] = tag.Byte(0)
wg["generate_structures"] = tag.Byte(1)
noise_overworld = tag.Compound({
    "type": tag.String("minecraft:noise"),
    "settings": tag.String("minecraft:overworld"),
    "biome_source": tag.Compound({
        "type": tag.String("minecraft:multi_noise"),
        "preset": tag.String("minecraft:overworld"),
    }),
})
wg["dimensions"]["minecraft:overworld"] = tag.Compound({
    "type": tag.String("minecraft:overworld"), "generator": noise_overworld
})
wg_file.save(worldgen_path, gzipped=True)

# Preserve vanilla-generated 26.3 per-dimension saved data and supply valid empty containers.
for dimension in ("overworld", "the_nether", "the_end"):
    base = WORLD / "dimensions/minecraft" / dimension
    (base / "region").mkdir(parents=True, exist_ok=True)
    (base / "entities").mkdir(parents=True, exist_ok=True)
    (base / "data").mkdir(parents=True, exist_ok=True)
    for dirname in ("region", "entities"):
        marker = base / dirname / ".keep"
        marker.write_text("Empty vanilla 26.3 storage directory; Minecraft fills this on play.\n", encoding="utf-8")
# 26.3 singleplayer layout (not legacy playerdata/).
for sub in ("data", "stats", "advancements"):
    p = WORLD / "players" / sub
    p.mkdir(parents=True, exist_ok=True)
    (p / ".keep").write_text("Player data is written by Minecraft after first join.\n", encoding="utf-8")
(WORLD / "data/minecraft/maps").mkdir(parents=True, exist_ok=True)
(WORLD / "data/minecraft/maps/.keep").write_text("Map data is written by Minecraft when created.\n", encoding="utf-8")
(WORLD / "README.txt").write_text(
    "Core Wars Arena — vanilla-layout Minecraft Java 26.3 save template.\n"
    "Contains the 26.3 split world metadata files and Core Wars datapack, enabled in level.dat.\n"
    "Normal world terrain is generated by Minecraft on first open. Run /function corewars:arena in the cleared spawn area.\n"
    "The save is based on a vanilla-26.3-authored world-layout fixture, with the original flat test chunk data removed and normal Overworld generation configured.\n"
    "NBT/ZIP can be statically checked, but only Minecraft itself can confirm a clean load. Open in 26.3 and keep a backup.\n",
    encoding="utf-8",
)
print(WORLD)

# Original 64x64 pixel-art save icon; no third-party artwork.
try:
    from PIL import Image, ImageDraw
    im = Image.new("RGB", (64, 64), (12, 18, 34))
    d = ImageDraw.Draw(im)
    # inset frame and dark arena floor
    d.rectangle((2, 2, 61, 61), outline=(40, 58, 82), width=2)
    d.rectangle((8, 43, 55, 55), fill=(25, 34, 51))
    d.rectangle((8, 40, 55, 42), fill=(53, 67, 85))
    # left red and right cyan fortress blocks
    for x in (11, 16, 21):
        d.rectangle((x, 30, x+3, 39), fill=(119, 42, 55), outline=(218, 75, 81))
    for x in (40, 45, 50):
        d.rectangle((x, 30, x+3, 39), fill=(28, 89, 112), outline=(73, 204, 225))
    # glowing central core crystal
    d.polygon([(32, 12), (42, 23), (39, 37), (32, 42), (25, 37), (22, 23)], fill=(53, 209, 218), outline=(183, 255, 249))
    d.polygon([(32, 17), (37, 24), (32, 36), (27, 24)], fill=(211, 255, 248))
    d.line((12, 48, 29, 31), fill=(248, 92, 94), width=3)
    d.line((52, 48, 35, 31), fill=(75, 222, 236), width=3)
    d.rectangle((28, 46, 35, 53), fill=(232, 190, 82), outline=(255, 232, 155))
    im.save(WORLD / "icon.png", format="PNG", optimize=True)
except ImportError:
    pass
