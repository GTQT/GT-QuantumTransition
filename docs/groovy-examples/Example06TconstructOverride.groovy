// Example 06: Override a Tinkers' Construct smeltery melting recipe after GTQTPackCompat.
// GTQTPackCompat registers tconstruct:clear_glass -> 1000 mB glass during postInit (before GroovyScript),
// so mods.tconstruct.melting.removeByInput(...) removes it cleanly and registers the user's override.

boolean removed = mods.tconstruct.melting.removeByInput(item('tconstruct:clear_glass'))
if (!removed) {
    log.errorMC('GrSFixture06: expected TConstruct melting recipe for tconstruct:clear_glass not found')
} else {
    mods.tconstruct.melting.recipeBuilder()
        .input(item('tconstruct:clear_glass'))
        .fluidOutput(fluid('glass') * 1000)
        .time(1000)
        .register()
    log.infoMC('GrSFixture06: TConstruct override OK')
}
