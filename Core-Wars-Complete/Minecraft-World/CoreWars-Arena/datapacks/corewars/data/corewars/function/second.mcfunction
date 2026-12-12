scoreboard players set #clock cw 0
scoreboard players remove #time cw 1
execute if score #prep cw matches 1.. run scoreboard players remove #prep cw 1
title @a actionbar {"text":"TIME ","color":"aqua","extra":[{"score":{"name":"#time","objective":"cw"},"color":"white"},{"text":"s  |  RED CORE ","color":"red"},{"score":{"name":"#red_hp","objective":"cw"},"color":"white"},{"text":"  BLUE CORE ","color":"aqua"},{"score":{"name":"#blue_hp","objective":"cw"},"color":"white"},{"text":"  | PREP ","color":"gold"},{"score":{"name":"#prep","objective":"cw"},"color":"white"}]}
execute if score #time cw matches ..0 run function corewars:finish
