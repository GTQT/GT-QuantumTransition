// Example 03: Add a custom GregTech CEu machine recipe via recipemap('assembler').
// Uses circuitMeta(30) to avoid colliding with official GTCEu/GTQTCore/GTQTPackCompat recipes.

recipemap('assembler').recipeBuilder()
    .inputs(item('minecraft:clay_ball') * 4, item('minecraft:brick') * 2)
    .circuitMeta(30)
    .outputs(item('minecraft:flower_pot') * 2)
    .duration(40)
    .EUt(16)
    .buildAndRegister()

log.infoMC('GrSFixture03: GTCEu assembler recipe OK')
