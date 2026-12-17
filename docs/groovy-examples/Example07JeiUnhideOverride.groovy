// SIDE: CLIENT
// Example 07: Un-hide an item hidden by GTQTPackCompat's PackJeiPlugin at runtime and verify it in HEI.
// PackJeiPlugin hides forestry:apatite (and forestry:ingot_copper) via removeIngredientsAtRuntime during
// onRuntimeAvailable; GroovyScript's JeiStarterMixin injects afterRuntimeAvailable at sendRuntime TAIL,
// so mods.jei.ingredient.add(...) restores forestry:apatite cleanly.

import mezz.jei.Internal
import mezz.jei.api.ingredients.VanillaTypes
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraftforge.fml.common.gameevent.TickEvent

mods.jei.ingredient.add(item('forestry:apatite'))

def apatiteItem = Item.getByNameOrId('forestry:apatite')
def sentinelHiddenItem = Item.getByNameOrId('forestry:ingot_copper')
if (apatiteItem == null) {
    log.errorMC('GrSFixture07: forestry:apatite item not registered')
} else {
    def verifiedRegistry = null

    // Uses === (ScriptBytecodeAdapter.compareIdentical) so Groovy never initializes a MetaClass
    // on arbitrary Item subclasses in HEI's live ingredient registry.
    event_manager.listen { TickEvent.ClientTickEvent event ->
        if (Internal.getRuntime() == null || !Internal.hasIngredientFilter()) {
            return
        }
        def registry = Internal.getIngredientRegistry()
        if (registry === verifiedRegistry) {
            return
        }

        boolean apatitePresent = false
        boolean sentinelPresent = false
        for (ItemStack stack : registry.getAllIngredients(VanillaTypes.ITEM)) {
            if (stack == null || stack.isEmpty()) {
                continue
            }
            Item item = stack.getItem()
            if (item === apatiteItem) {
                apatitePresent = true
            } else if (sentinelHiddenItem != null && item === sentinelHiddenItem) {
                sentinelPresent = true
            }
        }

        // Wait until HEI drains PackJeiPlugin's delegated removeIngredientsAtRuntime (hiding the sentinel)
        // and GroovyScript's queued addIngredientsAtRuntime (restoring forestry:apatite).
        if (sentinelHiddenItem != null && sentinelPresent) {
            return
        }

        verifiedRegistry = registry
        if (apatitePresent) {
            log.infoMC('GrSFixture07: HEI unhide forestry:apatite VERIFIED')
        } else {
            log.errorMC('GrSFixture07: forestry:apatite missing from HEI after mods.jei.ingredient.add')
        }
    }
}
