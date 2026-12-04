package foo.starred.athen.modules.impl.general

import foo.starred.athen.annotations.impl.AthenModuleScope
import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.api.location.island.impl.PresetSkyBlockIsland
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.events.GuiEvent
import foo.starred.athen.modules.Module
import foo.starred.kbus.extensions.runWhen
import foo.starred.kontext.api.format.extension.string.stripped
import net.minecraft.world.item.BlockItem
import net.minecraft.world.level.block.StainedGlassPaneBlock

@LoadableAthenModule
@AthenModuleScope(skyblock = true)
object BlockPaneClicks : Module(
    "Block pane clicks",
    "Blocks clicking glass panes in menus",
    ConfigCategory.GENERAL
) {
    init {
        on<GuiEvent.Slots.Input.Click> {
            val stack = slot?.item ?: return@on
            val block = (stack.item as? BlockItem)?.block

            if (block !is StainedGlassPaneBlock) return@on
            if (stack.hoverName.stripped().isNotBlank()) return@on

            cancel()
        }.runWhen(PresetSkyBlockIsland.THE_CATACOMBS.state.map { !it })
    }
}
