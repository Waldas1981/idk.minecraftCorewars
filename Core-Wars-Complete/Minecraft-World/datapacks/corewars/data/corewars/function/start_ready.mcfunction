scoreboard players set #state cw 1
scoreboard players set #time cw 600
scoreboard players set #prep cw 60
scoreboard players set #clock cw 0
scoreboard players set #red_hp cw 100
scoreboard players set #blue_hp cw 100
scoreboard players add #round cw 1
function corewars:arena
tp @a[team=cw_red] -16 64 0
tp @a[team=cw_blue] 16 64 0
gamemode adventure @a[team=cw_red]
gamemode adventure @a[team=cw_blue]
title @a title {"text":"CORE WARS","color":"aqua","bold":true}
title @a subtitle {"text":"60 seconds to prepare — defend your core!","color":"gold"}
playsound minecraft:entity.ender_dragon.growl master @a ~ ~ ~ 0.6 1.2
