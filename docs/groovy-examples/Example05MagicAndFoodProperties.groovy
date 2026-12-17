// Example 05: Add custom recipes using Pollution's MagicRecipeProperties and DrTech's food builders.
// Verified APIs:
//   - Pollution: recipemap('magic_chemical_reactor') (SimpleRecipeBuilder) + static fluent helpers on
//     meowmel.pollution.api.recipes.properties.MagicRecipeProperties (manaPerTick, visPerCraft, etc.).
//   - DrTech:
//     * recipemap('baking_oven')          -> FoodBakingOvenRecipeBuilder:         .temperature(int)
//       (onRecipeBuild automatically derives the matching electric_baking_oven recipe at duration/4)
//     * recipemap('electric_baking_oven') -> FoodElectricBakingOvenRecipeBuilder: .setTemp(int) (> 300)

import meowmel.pollution.api.recipes.properties.MagicRecipeProperties

// 1) Pollution: Magic Chemical Reactor with Mana/t and Vis/craft properties
def magicBuilder = recipemap('magic_chemical_reactor').recipeBuilder()
    .inputs(item('minecraft:glowstone_dust') * 2, item('minecraft:redstone') * 2)
    .fluidInputs(fluid('water') * 250)
    .circuitMeta(31)
    .outputs(item('minecraft:blaze_powder'))
    .duration(60)
    .EUt(30)
MagicRecipeProperties.manaPerTick(magicBuilder, 100L)
MagicRecipeProperties.visPerCraft(magicBuilder, 10)
magicBuilder.buildAndRegister()

// 2) DrTech: Primitive Baking Oven (FoodBakingOvenRecipeBuilder -> also derives electric_baking_oven)
recipemap('baking_oven').recipeBuilder()
    .inputs(item('minecraft:beetroot') * 2, item('minecraft:coal', 0))
    .outputs(item('minecraft:baked_potato'))
    .temperature(450)
    .duration(200)
    .buildAndRegister()

// 3) DrTech: Electric Baking Oven directly (FoodElectricBakingOvenRecipeBuilder)
recipemap('electric_baking_oven').recipeBuilder()
    .inputs(item('minecraft:melon') * 4)
    .outputs(item('minecraft:pumpkin_pie'))
    .setTemp(500)
    .duration(80)
    .buildAndRegister()

log.infoMC('GrSFixture05: Pollution+DrTech custom builders OK')
