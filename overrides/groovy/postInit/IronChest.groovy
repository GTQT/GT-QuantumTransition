// Migrated from scripts/IronChest.zs for GTCEu 2.0 GroovyScript compatibility
def assembler = mods.gregtech.assembler

// Iron, Gold, Diamond, Copper, Silver, Obsidian and Dirt Chest (meta 5 Crystal has no default crafting recipe)
[0, 1, 2, 3, 4, 6, 7].each { meta ->
    crafting.removeByOutput(item('ironchest:iron_chest', meta))
}

// Iron Chest
crafting.addShaped(item('ironchest:iron_chest', 0), [
    [ore('screwIron'), ore('plateIron'), ore('screwIron')],
    [ore('plateIron'), item('minecraft:chest'), ore('plateIron')],
    [ore('toolHammer'), ore('plateIron'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(item('minecraft:chest'), ore('plateIron') * 3)
    .outputs(item('ironchest:iron_chest', 0))
    .circuitMeta(15)
    .duration(150)
    .EUt(16)
    .buildAndRegister()

// Gold Chest
crafting.addShaped(item('ironchest:iron_chest', 1), [
    [ore('screwGold'), ore('plateDoubleGold'), ore('screwGold')],
    [ore('plateDoubleGold'), item('minecraft:chest'), ore('plateDoubleGold')],
    [ore('toolHammer'), ore('plateDoubleGold'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(item('minecraft:chest'), ore('plateDoubleGold') * 3)
    .outputs(item('ironchest:iron_chest', 1))
    .circuitMeta(15)
    .duration(250)
    .EUt(64)
    .buildAndRegister()

// Diamond Chest
crafting.addShaped(item('ironchest:iron_chest', 2), [
    [ore('screwDiamond'), ore('plateDiamond'), ore('screwDiamond')],
    [ore('plateDiamond'), item('minecraft:chest'), ore('plateDiamond')],
    [ore('toolHammer'), ore('plateDiamond'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(item('minecraft:chest'), ore('plateDiamond') * 3)
    .outputs(item('ironchest:iron_chest', 2))
    .circuitMeta(15)
    .duration(300)
    .EUt(120)
    .buildAndRegister()

// Copper Chest
crafting.addShaped(item('ironchest:iron_chest', 3), [
    [ore('screwCopper'), ore('plateDoubleCopper'), ore('screwCopper')],
    [ore('plateDoubleCopper'), item('minecraft:chest'), ore('plateDoubleCopper')],
    [ore('toolHammer'), ore('plateDoubleCopper'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(item('minecraft:chest'), ore('plateDoubleCopper') * 3)
    .outputs(item('ironchest:iron_chest', 3))
    .circuitMeta(15)
    .duration(100)
    .EUt(7)
    .buildAndRegister()

// Silver Chest
crafting.addShaped(item('ironchest:iron_chest', 4), [
    [ore('screwSilver'), ore('plateDoubleSilver'), ore('screwSilver')],
    [ore('plateDoubleSilver'), item('minecraft:chest'), ore('plateDoubleSilver')],
    [ore('toolHammer'), ore('plateDoubleSilver'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(item('minecraft:chest'), ore('plateDoubleSilver') * 3)
    .outputs(item('ironchest:iron_chest', 4))
    .circuitMeta(15)
    .duration(200)
    .EUt(30)
    .buildAndRegister()

// Glass Chest
crafting.addShaped(item('ironchest:iron_chest', 5), [
    [ore('screwDiamond'), ore('plateGlass'), ore('screwDiamond')],
    [ore('plateGlass'), item('ironchest:iron_chest', 2), ore('plateGlass')],
    [ore('toolHammer'), ore('plateGlass'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(item('ironchest:iron_chest', 2), ore('plateGlass') * 4)
    .outputs(item('ironchest:iron_chest', 5))
    .circuitMeta(15)
    .duration(350)
    .EUt(256)
    .buildAndRegister()

// Obsidian Chest
crafting.addShaped(item('ironchest:iron_chest', 6), [
    [ore('screwDiamond'), ore('plateObsidian'), ore('screwDiamond')],
    [ore('plateObsidian'), item('ironchest:iron_chest', 2), ore('plateObsidian')],
    [ore('toolHammer'), ore('plateObsidian'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(item('ironchest:iron_chest', 2), ore('plateObsidian') * 3)
    .outputs(item('ironchest:iron_chest', 6))
    .circuitMeta(15)
    .duration(400)
    .EUt(256)
    .buildAndRegister()

// Dirt Chest
assembler.recipeBuilder()
    .inputs(item('minecraft:chest'), item('minecraft:dirt') * 8)
    .outputs(item('ironchest:iron_chest', 7))
    .duration(80)
    .EUt(1)
    .buildAndRegister()

// Upgrades
crafting.removeByOutput(item('ironchest:wood_iron_chest_upgrade'))
crafting.addShaped(item('ironchest:wood_iron_chest_upgrade'), [
    [ore('screwIron'), ore('plateIron'), ore('screwIron')],
    [ore('plateIron'), ore('plateWood'), ore('plateIron')],
    [ore('toolHammer'), ore('plateIron'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateWood'), ore('plateIron') * 2)
    .outputs(item('ironchest:wood_iron_chest_upgrade'))
    .circuitMeta(16)
    .duration(150)
    .EUt(16)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:wood_copper_chest_upgrade'))
crafting.addShaped(item('ironchest:wood_copper_chest_upgrade'), [
    [ore('screwCopper'), ore('plateCopper'), ore('screwCopper')],
    [ore('plateCopper'), ore('plateWood'), ore('plateCopper')],
    [ore('toolHammer'), ore('plateCopper'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateWood'), ore('plateCopper') * 2)
    .outputs(item('ironchest:wood_copper_chest_upgrade'))
    .circuitMeta(16)
    .duration(150)
    .EUt(16)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:copper_iron_chest_upgrade'))
crafting.addShaped(item('ironchest:copper_iron_chest_upgrade'), [
    [ore('screwIron'), ore('plateIron'), ore('screwIron')],
    [ore('plateIron'), ore('plateCopper'), ore('plateIron')],
    [ore('toolHammer'), ore('plateIron'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateCopper'), ore('plateIron') * 2)
    .outputs(item('ironchest:copper_iron_chest_upgrade'))
    .circuitMeta(16)
    .duration(400)
    .EUt(30)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:copper_silver_chest_upgrade'))
crafting.addShaped(item('ironchest:copper_silver_chest_upgrade'), [
    [ore('screwSilver'), ore('plateSilver'), ore('screwSilver')],
    [ore('plateSilver'), ore('plateCopper'), ore('plateSilver')],
    [ore('toolHammer'), ore('plateSilver'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateCopper'), ore('plateSilver') * 2)
    .outputs(item('ironchest:copper_silver_chest_upgrade'))
    .circuitMeta(16)
    .duration(400)
    .EUt(30)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:iron_gold_chest_upgrade'))
crafting.addShaped(item('ironchest:iron_gold_chest_upgrade'), [
    [ore('screwGold'), ore('plateGold'), ore('screwGold')],
    [ore('plateGold'), ore('plateIron'), ore('plateGold')],
    [ore('toolHammer'), ore('plateGold'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateIron'), ore('plateGold') * 2)
    .outputs(item('ironchest:iron_gold_chest_upgrade'))
    .circuitMeta(16)
    .duration(500)
    .EUt(64)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:silver_gold_chest_upgrade'))
crafting.addShaped(item('ironchest:silver_gold_chest_upgrade'), [
    [ore('screwGold'), ore('plateGold'), ore('screwGold')],
    [ore('plateGold'), ore('plateSilver'), ore('plateGold')],
    [ore('toolHammer'), ore('plateGold'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateSilver'), ore('plateGold') * 2)
    .outputs(item('ironchest:silver_gold_chest_upgrade'))
    .circuitMeta(16)
    .duration(500)
    .EUt(64)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:gold_diamond_chest_upgrade'))
crafting.addShaped(item('ironchest:gold_diamond_chest_upgrade'), [
    [ore('screwDiamond'), ore('plateDiamond'), ore('screwDiamond')],
    [null, ore('plateGold'), null],
    [ore('toolHammer'), ore('plateDiamond'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateGold'), ore('plateDiamond') * 2)
    .outputs(item('ironchest:gold_diamond_chest_upgrade'))
    .circuitMeta(16)
    .duration(600)
    .EUt(120)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:diamond_crystal_chest_upgrade'))
crafting.addShaped(item('ironchest:diamond_crystal_chest_upgrade'), [
    [ore('screwDiamond'), ore('plateGlass'), ore('screwDiamond')],
    [ore('plateGlass'), ore('plateDiamond'), ore('plateGlass')],
    [ore('toolHammer'), ore('plateGlass'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateDiamond'), ore('plateGlass') * 2)
    .outputs(item('ironchest:diamond_crystal_chest_upgrade'))
    .circuitMeta(16)
    .duration(800)
    .EUt(256)
    .buildAndRegister()

crafting.removeByOutput(item('ironchest:diamond_obsidian_chest_upgrade'))
crafting.addShaped(item('ironchest:diamond_obsidian_chest_upgrade'), [
    [ore('screwDiamond'), ore('plateObsidian'), ore('screwDiamond')],
    [ore('plateObsidian'), ore('plateDiamond'), ore('plateObsidian')],
    [ore('toolHammer'), ore('plateObsidian'), ore('toolScrewdriver')]
])
assembler.recipeBuilder()
    .inputs(ore('plateDiamond'), ore('plateObsidian') * 2)
    .outputs(item('ironchest:diamond_obsidian_chest_upgrade'))
    .circuitMeta(16)
    .duration(800)
    .EUt(256)
    .buildAndRegister()
