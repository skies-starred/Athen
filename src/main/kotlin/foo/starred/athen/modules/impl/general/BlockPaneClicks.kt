package foo.starred.athen.modules.impl.general

import foo.starred.athen.annotations.impl.AthenModuleScope
import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.api.location.island.impl.PresetSkyBlockIsland
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.events.GuiEvent
import foo.starred.athen.modules.Module
import foo.starred.kontext.api.format.extension.string.stripped
import net.minecraft.core.registries.BuiltInRegistries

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

            // matches every <color>_stained_glass_pane
            if (!BuiltInRegistries.ITEM.getKey(stack.item).path.endsWith("glass_pane")) return@on

            if (stack.hoverName.stripped() != "") return@on

            // terminals use glass panes, so don't block in dungeons. you can't/don't open many menus in dungeons anyways
            if (PresetSkyBlockIsland.THE_CATACOMBS.state.value) return@on

            cancel()
        }
    }
}
