execute unless score @s cw_coins matches 40.. run tellraw @s {"text":"Not enough coins (40 required).","color":"red"}
execute if score @s cw_coins matches 40.. run scoreboard players remove @s cw_coins 40
execute if score @s cw_coins matches 0.. run give @s minecraft:iron_sword[minecraft:custom_name='{"text":"Core Wars Iron Blade","color":"aqua","italic":false}',minecraft:unbreakable={}] 1
execute if score @s cw_coins matches 0.. run tellraw @s {"text":"Purchased Iron Blade for 40 coins.","color":"green"}
