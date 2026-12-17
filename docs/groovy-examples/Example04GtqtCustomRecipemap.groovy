// Example 04: Add custom recipes to GTQTCore RecipeMaps using their native custom RecipeBuilders.
// Verified GTQTCore builder methods:
//   - recipemap('chemical_plant')    -> ChemicalPlantBuilder:   .tired(int), .catalyst(ItemStack)
//   - recipemap('precise_assembler') -> PreciseAssemblerBuilder: .tired(int), .CWUt(int)

recipemap('chemical_plant').recipeBuilder()
    .tired(1)
    .catalyst(item('minecraft:blaze_powder'))
    .inputs(item('minecraft:coal', 0) * 2)
    .fluidInputs(fluid('water') * 500)
    .circuitMeta(31)
    .outputs(item('minecraft:coal', 1) * 2)
    .duration(40)
    .EUt(30)
    .buildAndRegister()

recipemap('precise_assembler').recipeBuilder()
    .tired(1)
    .CWUt(16)
    .inputs(item('minecraft:iron_ingot') * 2, item('minecraft:redstone') * 4)
    .fluidInputs(fluid('water') * 250)
    .circuitMeta(31)
    .outputs(item('minecraft:compass'))
    .duration(40)
    .EUt(120)
    .buildAndRegister()

log.infoMC('GrSFixture04: GTQTCore custom builder OK')
