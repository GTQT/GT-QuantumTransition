// Example 01: Add a new vanilla shaped crafting recipe.
// Copy into overrides/groovy/postInit/ (or <instance>/groovy/postInit/) to activate.
// Filenames MUST start with a letter and use only [a-zA-Z0-9_] (GroovyScript FileUtil.validateScriptPath).

crafting.addShaped('gtqt:example_glowstone_torch', item('minecraft:torch') * 8, [
    [item('minecraft:glowstone_dust')],
    [item('minecraft:stick')]
])

log.infoMC('GrSFixture01: added vanilla shaped recipe OK')
