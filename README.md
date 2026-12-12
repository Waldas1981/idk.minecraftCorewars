# Core Wars — Java 26.3 datapack prototype

This repository contains a **partially playable, host-authoritative vanilla datapack prototype**. The 26.3 pack format target is 121. It now includes symmetric arena generation, team assignment, a 60-second preparation phase, a 10-minute timer, manually invoked team-checked core damage, one-time match rewards, an initial coin balance and one working shop purchase. This remains an early prototype: it is not the complete feature-rich game requested, and it has not been launched or multiplayer-tested in Minecraft.

## Install and start

1. Back up the world. Use Minecraft Java **26.3**.
2. Copy `Core-Wars-Complete/Data-Pack` into the world's `datapacks` folder (folder name may be `corewars`) and run `/reload`.
3. Because the prototype exposes function commands directly, the host must have command permission/cheats enabled; players using the clickable shop/classes need permission to run those commands too. Run `/function corewars:help` in chat for the command list.
4. Each player runs `/function corewars:join` once. Assign exactly one player to each side, e.g. `/team join cw_red Alice` and `/team join cw_blue Bob`.
5. Run `/function corewars:arena` in a **cleared test area**. This overwrites x/z -32..32 at y=63..72, changes world spawn and does not provide rollback/restoration.
6. Start `/function corewars:start`. Players are teleported to their symmetric bases, set to Adventure, and get 60 seconds protected preparation followed by a 10-minute round.
7. When preparation ends, each assigned player can invoke `/function corewars:hit_red_core` (blue side) or `/function corewars:hit_blue_core` (red side). Each invocation applies 10 core damage. This is a prototype command interaction, **not proximity-based physical core combat**.
8. `/function corewars:shop` displays the starter shop and clickable 40-coin iron blade purchase. Shop functions must be run by the player; initialize balance with `corewars:join`.

Stop early with `/function corewars:stop`. One-time victory coins are 100 to the winning team and 25 to the losing team. The timer ending is a draw. A short victory screen is followed by the ability to start a rematch. Test these flows in a throwaway world; command syntax/behavior has not been validated by a live 26.3 client.

## Multiplayer architecture

Datapack execution is on the world's authoritative game/server side. Friends joining a host world do not require a client mod for these vanilla functions. Client custom screens, bespoke rendering and client-side animation are **not** implemented; a host-side pack cannot make client mods execute for them. No resource pack, custom model, mod JAR, or multiplayer server requirement is included.

## Contents and delivery status

- `Core-Wars-Complete/Data-Pack/`: installable datapack source.
- `Core-Wars-Complete/Resource-Pack/`: status note only; no custom resources.
- `Core-Wars-Complete/Minecraft-World/`: datapack copy + instructions only, not a world save.
- `Core-Wars-Complete/Source-Code/`: datapack is the source; no Java/Gradle mod.
- `Core-Wars-Complete/Config/`: current prototype constants.
- `Core-Wars-Complete/Asset-Credits/`: asset provenance; no external assets included.

A Java 26.3 save folder and separate world ZIP now exist. The save uses the 26.3 split metadata layout based on a vanilla-26.3-authored fixture, with `level.dat`, split world data, dimension storage folders, player folders, an icon, and the enabled datapack. It has not been opened in Minecraft; arena terrain is created on demand by a function, and there is no prebuilt lobby/training world. There is still no compiled mod JAR, separate resource pack ZIP with assets, or full project feature completion. Eight starter class-loadout functions are included as simple vanilla effect/item kits, not the requested deep progression/active-skill class system. The current arena function is intentionally destructive in its footprint and has no reset function. Use a clean world.

## Not implemented / not acceptance-tested

Automatic core damage through attacks, real core blocks/entities/models, safe region-protected building and reset, disconnect/reconnect handling, player statistics/history/replay, full economy validation, purchase inventory anti-exploit safeguards, broad shop/catalog, 8 classes, abilities, bosses, secret crafting, black market, 20 events, traps/raids, weapon mastery, bounties, custom UI/HUD/keybind, polished resource pack, lobby/training world, animations/sounds, performance profiling and full acceptance testing are all outstanding. The starter sword purchase is a demonstrator, not a 100-item shop. No claim of bug-free operation is made.
