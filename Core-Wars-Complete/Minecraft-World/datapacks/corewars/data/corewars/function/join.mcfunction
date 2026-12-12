execute unless score @s cw_joined matches 1 run scoreboard players set @s cw_coins 100
execute unless score @s cw_joined matches 1 run tellraw @s {"text":"Welcome to Core Wars! Starting balance: 100 coins.","color":"gold"}
scoreboard players set @s cw_joined 1
