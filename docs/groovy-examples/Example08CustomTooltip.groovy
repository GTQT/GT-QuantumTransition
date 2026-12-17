// SIDE: CLIENT
// Example 08: Reload-safe client item tooltip listener using === identity comparison.
// GroovyScriptSandbox.preRun() resets GroovyEventManager on /gs reload, and pre-resolving the target Item
// with === avoids initializing Groovy MetaClasses on arbitrary hovered mod Item subclasses.

import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.util.text.TextFormatting
import net.minecraftforge.event.entity.player.ItemTooltipEvent

def compassItem = Item.getByNameOrId('minecraft:compass')
def tooltipLine = TextFormatting.AQUA.toString() + 'GTQT GroovyScript Example Tooltip'

if (compassItem != null) {
    event_manager.listen { ItemTooltipEvent event ->
        ItemStack stack = event.getItemStack()
        if (stack == null || stack.isEmpty()) {
            return
        }
        if (stack.getItem() === compassItem) {
            def tooltip = event.getToolTip()
            if (!tooltip.contains(tooltipLine)) {
                tooltip.add(tooltipLine)
            }
        }
    }
    log.infoMC('GrSFixture08: client tooltip listener registered OK')
}
