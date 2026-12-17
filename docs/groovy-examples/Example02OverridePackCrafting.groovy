// Example 02: Override an official GTQTPackCompat crafting recipe by exact ResourceLocation.
// GTQTPackCompat registers crafting recipes during RegistryEvent.Register<IRecipe> (EventPriority.LOWEST),
// strictly before GroovyScript postInit runs, so user scripts can cleanly replace them.

import net.minecraft.util.ResourceLocation
import net.minecraftforge.fml.common.registry.ForgeRegistries

def officialId = new ResourceLocation('gtqtpackcompat', 'ironchest/iron_chest')
if (ForgeRegistries.RECIPES.getValue(officialId) == null) {
    log.errorMC('GrSFixture02: expected official recipe {} not found', officialId)
} else {
    crafting.remove(officialId)
    crafting.addShaped('gtqt:example_iron_chest_override', item('ironchest:iron_chest', 0), [
        [ore('plateIron'), ore('plateIron'), ore('plateIron')],
        [ore('plateIron'), item('minecraft:chest'), ore('plateIron')],
        [ore('plateIron'), ore('plateIron'), ore('plateIron')]
    ])
    log.infoMC('GrSFixture02: replaced gtqtpackcompat recipe OK')
}
