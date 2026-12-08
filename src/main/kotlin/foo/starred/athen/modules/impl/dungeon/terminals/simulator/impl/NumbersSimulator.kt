package foo.starred.athen.modules.impl.dungeon.terminals.simulator.impl

import foo.starred.athen.api.dungeon.terminals.TerminalType
import foo.starred.athen.modules.impl.dungeon.terminals.simulator.base.ITerminalSim
import foo.starred.athen.modules.impl.dungeon.terminals.simulator.base.SimulatorMenu
import foo.starred.kontext.api.EMPTY_COMPONENT
import net.minecraft.core.component.DataComponents
import net.minecraft.network.chat.Component
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items

class NumbersSimulator : ITerminalSim(TerminalType.NUMBERS) {
    private val ints = (1..10).shuffled()

    override fun s(): Map<Int, ItemStack> {
        var i = 0
        return buildMap {
            // for (row in 1..2) for (col in 2..6) put(row * 9 + col, pane(ints[i++]))
            for (row in 1..2) for (col in 1..7) put(row * 9 + col, pane(ints[i++]))
        }
    }

    override fun click(slot: Slot, button: Int) {
        if (slot.item.item != Items.STAINED_GLASS_PANE.red()) return
        if (slot.containerSlot != min()?.containerSlot) return

        mapOf(slot.containerSlot to pane(slot.item.count, true)).a()
        if (c()) SimulatorMenu.a()
    }

    private fun min(): Slot? {
        var b: Slot? = null
        var m = Int.MAX_VALUE

        for (s in slots) {
            val it = s.item
            if (it.item != Items.STAINED_GLASS_PANE.red()) continue

            val count = it.count
            if (count < m) {
                m = count
                b = s
            }
        }

        return b
    }

    private fun c(): Boolean {
        for (s in slots) if (s.item.item == Items.STAINED_GLASS_PANE.red()) return false
        return true
    }

    private fun pane(number: Int, completed: Boolean = false): ItemStack =
        ItemStack(if (completed) Items.STAINED_GLASS_PANE.lime() else Items.STAINED_GLASS_PANE.red(), number).apply {
            set(DataComponents.CUSTOM_NAME, if (completed) EMPTY_COMPONENT else Component.literal("§a$number"))
        }
}
