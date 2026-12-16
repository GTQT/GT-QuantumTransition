// Migrated from scripts/TConstruct/Cast.zs for GTCEu 2.0 GroovyScript compatibility
mods.gregtech.compressor.recipeBuilder()
    .inputs(item('tconstruct:materials') * 3)
    .outputs(item('tconstruct:seared', 3))
    .duration(300)
    .EUt(16)
    .buildAndRegister()

def castParts = [
    'tconstruct:tool_rod',
    'tconstruct:sharpening_kit',
    'tconstruct:pick_head',
    'tconstruct:tough_binding',
    'tconstruct:shard',
    'tconstruct:kama_head',
    'tconstruct:binding',
    'tconstruct:wide_guard',
    'tconstruct:bow_string',
    'tconstruct:hammer_head',
    'tconstruct:excavator_head',
    'tconstruct:large_plate',
    'tconstruct:bow_limb',
    'tconstruct:scythe_head',
    'tconstruct:pan_head',
    'tconstruct:arrow_head',
    'tconstruct:hand_guard',
    'tconstruct:fletching',
    'tconstruct:axe_head',
    'tconstruct:tough_tool_rod',
    'tconstruct:large_sword_blade',
    'tconstruct:broad_axe_head',
    'tconstruct:shovel_head',
    'tconstruct:cross_guard',
    'tconstruct:sword_blade',
    'tconstruct:sign_head',
    'tconstruct:knife_blade'
]

castParts.eachWithIndex { partType, idx ->
    mods.gregtech.forming_press.recipeBuilder()
        .inputs(item('tconstruct:cast'))
        .outputs(item('tconstruct:cast').withNbt(['PartType': partType]))
        .circuitMeta(idx + 1)
        .duration(5)
        .EUt(16)
        .buildAndRegister()
}
