execute unless score #state cw matches 0 run tellraw @s {"text":"A match is already running.","color":"red"}
execute if score #state cw matches 0 if entity @a[team=cw_red,gamemode=!spectator] if entity @a[team=cw_blue,gamemode=!spectator] run function corewars:start_ready
execute if score #state cw matches 0 unless entity @a[team=cw_red,gamemode=!spectator] run tellraw @s {"text":"Assign one player to each team first: /team join cw_red <player> and /team join cw_blue <player>.","color":"red"}
execute if score #state cw matches 0 if entity @a[team=cw_red,gamemode=!spectator] unless entity @a[team=cw_blue,gamemode=!spectator] run tellraw @s {"text":"Assign a player to cw_blue first.","color":"red"}
