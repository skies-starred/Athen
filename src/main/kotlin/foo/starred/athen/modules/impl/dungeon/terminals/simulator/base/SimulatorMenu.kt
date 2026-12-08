package foo.starred.athen.modules.impl.dungeon.terminals.simulator.base

import foo.starred.athen.api.dungeon.terminals.TerminalType
import foo.starred.athen.modules.impl.dungeon.terminals.simulator.impl.*
import foo.starred.kontext.api.format.extension.component.literal
import net.minecraft.core.component.DataComponents
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items

object SimulatorMenu : ITerminalSim(TerminalType.PANES, 27, "Simulator".literal()) {
    val s = mapOf(
        10 to Items.STAINED_GLASS_PANE.lime().pane("§aPanes"),
        11 to Items.STAINED_GLASS_PANE.red().pane("§cRubix"),
        12 to Items.STAINED_GLASS_PANE.cyan().pane("§bNumbers"),
        14 to Items.STAINED_GLASS_PANE.pink().pane("§dStarts With"),
        15 to Items.STAINED_GLASS_PANE.brown().pane("§6Select All"),
        16 to Items.STAINED_GLASS_PANE.purple().pane("§5Melody"),
        13 to Items.STAINED_GLASS_PANE.white().pane("§7Random")
    )

    override fun s(): Map<Int, ItemStack> = s

    override fun click(slot: Slot, button: Int) {
        when (slot.containerSlot) {
            10 -> PanesSimulator()
            11 -> RubixSimulator()
            12 -> NumbersSimulator()
            13 -> listOf(
                PanesSimulator(),
                RubixSimulator(),
                NumbersSimulator(),
                NameSimulator(),
                ColorSimulator(),
                MelodySimulator()
            ).random()
            14 -> NameSimulator()
            15 -> ColorSimulator()
            16 -> MelodySimulator()
            else -> return
        }.a()
    }

    private fun Item.pane(name: String): ItemStack =
        ItemStack(this).apply { set(DataComponents.CUSTOM_NAME, name.literal()) }
}
