execute if score #state cw matches 1 if score #settled cw matches 0 run scoreboard players set #settled cw 1
execute if score #settled cw matches 1 run scoreboard players set #state cw 2
execute if score #settled cw matches 1 run scoreboard players add @a[team=cw_red] cw_coins 100
execute if score #settled cw matches 1 run scoreboard players add @a[team=cw_blue] cw_coins 25
scoreboard players set #settled cw 0
title @a title {"text":"BLUE CORE DESTROYED","color":"aqua","bold":true}
title @a subtitle {"text":"Red team wins! Reward: 100 coins","color":"red"}
playsound minecraft:ui.toast.challenge_complete master @a ~ ~ ~ 1 1
schedule function corewars:post_match 5s replace
