# Run as a cw_red player with /function corewars:hit_blue_core. One hit per call; admin/host command trust applies.
execute unless score #state cw matches 1 run tellraw @s {"text":"No active match.","color":"red"}
execute if score #state cw matches 1 if score #prep cw matches 1.. run tellraw @s {"text":"Enemy core is shielded during preparation.","color":"gold"}
execute if score #state cw matches 1 if score #prep cw matches 0 if entity @s[team=cw_red] run scoreboard players remove #blue_hp cw 10
execute if score #state cw matches 1 if score #prep cw matches 0 if entity @s[team=cw_red] run tellraw @a [{"text":"BLUE CORE HIT! HP ","color":"aqua"},{"score":{"name":"#blue_hp","objective":"cw"},"color":"white"}]
execute if score #state cw matches 1 if score #prep cw matches 0 if entity @s[team=cw_red] if score #blue_hp cw matches ..0 run function corewars:blue_wins
execute if score #state cw matches 1 if entity @s[team=!cw_red] run tellraw @s {"text":"Only cw_red players can damage the blue core.","color":"red"}
