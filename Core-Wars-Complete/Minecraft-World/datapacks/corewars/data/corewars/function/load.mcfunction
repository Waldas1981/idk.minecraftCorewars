scoreboard objectives add cw dummy
scoreboard objectives add cw_coins dummy
scoreboard objectives add cw_joined dummy
scoreboard objectives add cw_crystals dummy
scoreboard objectives add cw_kills playerKillCount
scoreboard objectives add cw_deaths deathCount
scoreboard objectives add cw_hits minecraft.custom:minecraft.damage_dealt
scoreboard players add #state cw 0
scoreboard players add #time cw 0
scoreboard players add #prep cw 0
scoreboard players add #clock cw 0
scoreboard players add #round cw 0
scoreboard players add #settled cw 0
scoreboard players add #red_hp cw 100
scoreboard players add #blue_hp cw 100
team add cw_red
team modify cw_red color red
team modify cw_red friendlyFire false
team add cw_blue
team modify cw_blue color aqua
team modify cw_blue friendlyFire false
tellraw @a {"text":"[CORE WARS] Ready. See /function corewars:help","color":"aqua"}
