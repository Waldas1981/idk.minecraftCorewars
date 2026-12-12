# Run as a cw_blue player with /function corewars:hit_red_core. One hit per call; admin/host command trust applies.
execute unless score #state cw matches 1 run tellraw @s {"text":"No active match.","color":"red"}
execute if score #state cw matches 1 if score #prep cw matches 1.. run tellraw @s {"text":"Enemy core is shielded during preparation.","color":"gold"}
execute if score #state cw matches 1 if score #prep cw matches 0 if entity @s[team=cw_blue] run scoreboard players remove #red_hp cw 10
execute if score #state cw matches 1 if score #prep cw matches 0 if entity @s[team=cw_blue] run tellraw @a [{"text":"RED CORE HIT! HP ","color":"red"},{"score":{"name":"#red_hp","objective":"cw"},"color":"white"}]
execute if score #state cw matches 1 if score #prep cw matches 0 if entity @s[team=cw_blue] if score #red_hp cw matches ..0 run function corewars:red_wins
execute if score #state cw matches 1 if entity @s[team=!cw_blue] run tellraw @s {"text":"Only cw_blue players can damage the red core.","color":"red"}
