# Symmetric, bounded starter map. This overwrites x/z -32..32 at y=63..72; clear that area first.
fill -32 63 -32 32 63 32 minecraft:smooth_stone
fill -32 64 -32 32 72 -32 minecraft:deepslate_bricks
fill -32 64 32 32 72 32 minecraft:deepslate_bricks
fill -32 64 -31 -32 72 31 minecraft:deepslate_bricks
fill 32 64 -31 32 72 31 minecraft:deepslate_bricks
# Central divider with three openings, preserving mirrored routes.
fill 0 64 -32 0 69 32 minecraft:polished_deepslate
fill 0 64 -3 0 67 3 minecraft:air
fill -12 64 -10 -5 67 -4 minecraft:deepslate_bricks
fill 5 64 4 12 67 10 minecraft:deepslate_bricks
fill -10 64 -9 -6 64 -5 minecraft:polished_blackstone
fill 6 64 5 10 64 9 minecraft:polished_blackstone
setblock -8 65 -7 minecraft:respawn_anchor[charges=4]
setblock 8 65 7 minecraft:respawn_anchor[charges=4]
setblock -8 64 -7 minecraft:crying_obsidian
setblock 8 64 7 minecraft:crying_obsidian
setblock -20 64 0 minecraft:respawn_anchor[charges=4]
setblock 20 64 0 minecraft:respawn_anchor[charges=4]
setblock -20 63 0 minecraft:sea_lantern
setblock 20 63 0 minecraft:sea_lantern
setblock 0 64 0 minecraft:beacon
setworldspawn 0 64 0

