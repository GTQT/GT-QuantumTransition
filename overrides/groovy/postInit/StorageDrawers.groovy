// Migrated from scripts/StorageDrawers.zs for GTCEu 2.0 GroovyScript compatibility
def assembler = mods.gregtech.assembler

mods.jei.ingredient.removeAndHide(item('storagedrawers:upgrade_conversion'))

// Compacting Drawer
crafting.removeByOutput(item('storagedrawers:compdrawers'))
crafting.addShaped(item('storagedrawers:compdrawers'), [
    [ore('plateStainlessSteel'), ore('drawerBasic'), ore('plateStainlessSteel')],
    [ore('plateStainlessSteel'), item('storagedrawers:controller'), ore('plateStainlessSteel')],
    [ore('plateVoid'), ore('drawerBasic'), ore('plateVoid')]
])

// Drawer Controller
crafting.removeByOutput(item('storagedrawers:controller'))
crafting.addShaped(item('storagedrawers:controller'), [
    [ore('plateStainlessSteel'), ore('circuitLv'), ore('plateStainlessSteel')],
    [item('minecraft:repeater'), ore('drawerBasic'), item('minecraft:repeater')],
    [ore('plateEnderEye'), ore('plateDiamond'), ore('plateEnderEye')]
])

// Controller Slave
crafting.removeByOutput(item('storagedrawers:controllerslave'))
crafting.addShaped(item('storagedrawers:controllerslave'), [
    [ore('plateStainlessSteel'), ore('circuitMv'), ore('plateStainlessSteel')],
    [ore('plateRuby'), ore('drawerBasic'), ore('plateRuby')],
    [ore('plateDiamond'), ore('plateEnderEye'), ore('plateDiamond')]
])

// Framing Table
crafting.removeByOutput(item('storagedrawers:framingtable'))
crafting.addShaped(item('storagedrawers:framingtable'), [
    [ore('drawerBasic'), ore('drawerBasic'), ore('drawerBasic')],
    [ore('fenceWood'), ore('stickWood'), ore('fenceWood')],
    [ore('fenceWood'), null, ore('fenceWood')]
])

// Upgrade Template
crafting.removeByOutput(item('storagedrawers:upgrade_template'))
crafting.addShaped(item('storagedrawers:upgrade_template'), [
    [ore('screwSteel'), ore('craftingPiston'), ore('screwSteel')],
    [ore('screwSteel'), ore('drawerBasic'), ore('screwSteel')],
    [null, null, null]
])
assembler.recipeBuilder()
    .inputs(ore('drawerBasic'), ore('craftingPiston'))
    .outputs(item('storagedrawers:upgrade_template'))
    .duration(1200)
    .EUt(16)
    .buildAndRegister()

// Storage Upgrade I - V
def upgrades = [
    [0, ore('plateWood'), ore('plateIron'), ore('stickWood')],
    [1, ore('plateIron'), ore('plateSteel'), ore('stickIron')],
    [2, ore('plateGold'), ore('plateAluminium'), ore('stickIron')],
    [3, ore('plateDiamond'), ore('plateStainlessSteel'), ore('stickDiamond')],
    [4, ore('plateEmerald'), ore('plateTitanium'), ore('stickDiamond')]
]
upgrades.each { meta, outerPlate, corePlate, stick ->
    def out = item('storagedrawers:upgrade_storage', meta)
    crafting.removeByOutput(out)
    crafting.addShaped(out, [
        [outerPlate, item('storagedrawers:upgrade_template'), outerPlate],
        [item('storagedrawers:upgrade_template'), corePlate, item('storagedrawers:upgrade_template')],
        [outerPlate, stick, outerPlate]
    ])
}

// Void Upgrade
crafting.removeByOutput(item('storagedrawers:upgrade_void'))
crafting.addShaped(item('storagedrawers:upgrade_void'), [
    [ore('stickWood'), ore('wireGtSingleRedAlloy'), ore('stickWood')],
    [ore('plateRubber'), item('storagedrawers:upgrade_template'), ore('plateRubber')],
    [ore('stickWood'), ore('wireGtSingleRedAlloy'), ore('stickWood')]
])

// Redstone Upgrade
crafting.removeByOutput(item('storagedrawers:upgrade_redstone'))
crafting.addShaped(item('storagedrawers:upgrade_redstone'), [
    [ore('plateRedAlloy'), ore('stickWood'), ore('plateRedAlloy')],
    [ore('stickWood'), item('storagedrawers:upgrade_template'), ore('stickWood')],
    [ore('plateRedAlloy'), ore('wireGtSingleRedAlloy'), ore('plateRedAlloy')]
])

// Drawer Key
crafting.removeByOutput(item('storagedrawers:drawer_key'))
crafting.addShaped(item('storagedrawers:drawer_key'), [
    [null, ore('boltGold'), ore('plateSteel')],
    [item('storagedrawers:upgrade_template'), ore('plateSteel'), ore('stickGold')],
    [ore('plateGold'), null, null]
])

// Concealment Key
crafting.removeByOutput(item('storagedrawers:shroud_key'))
assembler.recipeBuilder()
    .inputs(item('storagedrawers:drawer_key'), ore('gemEnderEye'))
    .outputs(item('storagedrawers:shroud_key'))
    .duration(200)
    .EUt(30)
    .buildAndRegister()

// Personal Key
crafting.removeByOutput(item('storagedrawers:personal_key'))
assembler.recipeBuilder()
    .inputs(item('storagedrawers:drawer_key'), item('minecraft:name_tag'))
    .outputs(item('storagedrawers:personal_key'))
    .duration(200)
    .EUt(30)
    .buildAndRegister()

// Quantify Key
crafting.removeByOutput(item('storagedrawers:quantify_key'))
assembler.recipeBuilder()
    .inputs(item('storagedrawers:drawer_key'), item('minecraft:writable_book'))
    .outputs(item('storagedrawers:quantify_key'))
    .duration(200)
    .EUt(30)
    .buildAndRegister()

// MeowmelDrawers special upgrades (tiers 0..5)
def tierPlates = [
    0: item('gregtech:meta_plate', 51),
    1: item('gregtech:meta_plate', 324),
    2: item('gregtech:meta_plate', 2),
    3: item('gregtech:meta_plate', 323),
    4: item('gregtech:meta_plate', 113),
    5: item('gregtech:meta_plate', 2013)
]
def tmpl = item('storagedrawers:upgrade_template')
tierPlates.each { tier, plate ->
    crafting.addShaped(item('storagedrawers:produce_stone', tier), [
        [plate, tmpl, plate],
        [tmpl, item('minecraft:cobblestone'), tmpl],
        [plate, tmpl, plate]
    ])
    crafting.addShaped(item('storagedrawers:ender_linker', tier), [
        [plate, tmpl, plate],
        [tmpl, item('minecraft:ender_pearl'), tmpl],
        [plate, tmpl, plate]
    ])
    crafting.addShaped(item('storagedrawers:produce_water', tier), [
        [plate, tmpl, plate],
        [tmpl, item('minecraft:water_bucket'), tmpl],
        [plate, tmpl, plate]
    ])
}
