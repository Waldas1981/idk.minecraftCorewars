execute if score #state cw matches 2 run scoreboard players set #state cw 0
execute if score #state cw matches 0 run tellraw @a {"text":"Match finished. Reassign teams, then use /function corewars:start for a rematch.","color":"aqua"}
