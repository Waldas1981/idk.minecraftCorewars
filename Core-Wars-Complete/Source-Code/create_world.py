"""Generate a minimal Java 26.3 save container with the Core Wars datapack installed.

This creates valid gzip-compressed NBT metadata; Minecraft generates terrain on first open.
No Minecraft server/client is bundled, so open and validate the resulting save in 26.3.
Requires: pip install nbtlib
"""
from pathlib import Path
import shutil
import time
import nbtlib
from nbtlib import tag

ROOT = Path(__file__).resolve().parents[1]
WORLD = ROOT / "Minecraft-World" / "CoreWars-Arena"
PACK = ROOT / "Data-Pack"
if WORLD.exists():
    shutil.rmtree(WORLD)
(WORLD / "datapacks" / "corewars").mkdir(parents=True)
shutil.copytree(PACK, WORLD / "datapacks" / "corewars", dirs_exist_ok=True)

compound = tag.Compound
string = tag.String
int_ = tag.Int
long = tag.Long
byte = tag.Byte
short = tag.Short
list_ = tag.List

version = compound({"Id": int_(5023), "Name": string("26.3"), "Snapshot": byte(0)})
noise = compound({
    "type": string("minecraft:noise"),
    "settings": string("minecraft:overworld"),
    "biome_source": compound({
        "type": string("minecraft:multi_noise"),
        "preset": string("minecraft:overworld"),
    }),
})
flat_noise = compound({
    "type": string("minecraft:noise"),
    "settings": string("minecraft:nether"),
    "biome_source": compound({"type": string("minecraft:multi_noise"), "preset": string("minecraft:nether")}),
})
end_noise = compound({
    "type": string("minecraft:noise"),
    "settings": string("minecraft:end"),
    "biome_source": compound({"type": string("minecraft:the_end")}),
})
worldgen = compound({
    "seed": long(26032603),
    "generate_features": byte(1),
    "bonus_chest": byte(0),
    "dimensions": compound({
        "minecraft:overworld": compound({"type": string("minecraft:overworld"), "generator": noise}),
        "minecraft:the_nether": compound({"type": string("minecraft:the_nether"), "generator": flat_noise}),
        "minecraft:the_end": compound({"type": string("minecraft:the_end"), "generator": end_noise}),
    }),
})
gamerules = compound({
    "doDaylightCycle": string("false"), "doWeatherCycle": string("false"),
    "keepInventory": string("true"), "mobGriefing": string("false"),
    "doImmediateRespawn": string("true"), "doFireTick": string("false"),
    "commandBlockOutput": string("false"), "announceAdvancements": string("false"),
})
data = compound({
    "DataVersion": int_(5023),
    "Version": version,
    "LevelName": string("Core Wars Arena"),
    "LastPlayed": long(int(time.time() * 1000)),
    "RandomSeed": long(26032603),
    "GameType": int_(1),
    "MapFeatures": byte(1),
    "SpawnX": int_(0), "SpawnY": int_(80), "SpawnZ": int_(0),
    "Time": long(0), "DayTime": long(6000),
    "raining": byte(0), "rainTime": int_(0), "thundering": byte(0), "thunderTime": int_(0),
    "clearWeatherTime": int_(1000000),
    "Difficulty": byte(2), "DifficultyLocked": byte(0),
    "allowCommands": byte(1), "hardcore": byte(0),
    "DataPacks": compound({
        "Enabled": list_[string]([string("vanilla"), string("file/corewars")]),
        "Disabled": list_[string]([]),
    }),
    "WorldGenSettings": worldgen,
    "GameRules": gamerules,
    "initialized": byte(1),
})
nbtlib.File({"Data": data}, root_name="").save(WORLD / "level.dat", gzipped=True)
(WORLD / "README.txt").write_text(
    "Core Wars Arena — Java 26.3 world save container.\n"
    "The world includes the datapack at datapacks/corewars and is configured to enable it.\n"
    "On first open, Minecraft will generate terrain. Run /function corewars:arena only in a cleared test location; it overwrites x/z -32..32 at y=63..72.\n"
    "This generated save has not been opened in the game. Keep a backup and verify datapack loading before use.\n",
    encoding="utf-8",
)
print(WORLD)
