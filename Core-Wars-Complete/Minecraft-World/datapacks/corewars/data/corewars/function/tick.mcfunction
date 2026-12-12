execute if score #state cw matches 1 run scoreboard players add #clock cw 1
execute if score #state cw matches 1 if score #clock cw matches 20.. run function corewars:second
execute if score #state cw matches 1 if score #prep cw matches 1.. run title @a actionbar {"text":"PREPARATION — core shields active","color":"gold"}
execute if score #state cw matches 1 if score #prep cw matches 0 run title @a actionbar {"text":"BATTLE LIVE — destroy the enemy core!","color":"red"}
