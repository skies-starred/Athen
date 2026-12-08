package foo.starred.athen.modules.impl.dungeon.terminals.simulator.impl

import foo.starred.athen.api.dungeon.terminals.TerminalType
import foo.starred.athen.api.messaging.impl.MessagingAPI.mod
import foo.starred.athen.modules.impl.dungeon.terminals.simulator.base.ITerminalSim
import foo.starred.athen.modules.impl.dungeon.terminals.simulator.base.SimulatorMenu
import foo.starred.athen.utils.glint
import foo.starred.kontext.api.format.extension.component.literal
import net.minecraft.core.component.DataComponents
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.DyeColor
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import kotlin.random.Random

class ColorSimulator(
    private val t: Pair<DyeColor, List<Item>> = all.random()
) : ITerminalSim(
    TerminalType.COLORS,
    component = "Select all the ${t.first.name.replace("LIGHT_GRAY", "SILVER").replace("_", " ")} items!".literal()
) {
    override fun s(): Map<Int, ItemStack> = buildMap {
        val g = listOf(10..16, 19..25, 28..34, 37..43).random().random()

        val a = ArrayList<Item>()
        for (p in all) if (p != t) a.addAll(p.second)

        for (row in 1..4) for (col in 1..7) {
            val idx = row * 9 + col
            val pool = if (idx == g || Random.nextInt(4) == 0) t.second else a
            put(idx, ItemStack(pool[Random.nextInt(pool.size)]))
        }
    }

    override fun click(slot: Slot, button: Int) {
        val stack = slot.item.takeIf { it.item in t.second } ?: return "Invalid item! Does not match the color!".mod()
        mapOf(slot.containerSlot to stack.apply { set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true) }).a()
        if (slots.none { it.item.item in t.second && !it.item.glint() }) SimulatorMenu.a()
    }
}
private val all = listOf(
    DyeColor.WHITE to listOf(Items.STAINED_GLASS.white(), Items.WOOL.white(), net.minecraft.world.level.block.Blocks.CONCRETE.white().asItem(), Items.BONE_MEAL, Items.DYE.white()),
    DyeColor.BLUE to listOf(Items.STAINED_GLASS.blue(), Items.WOOL.blue(), net.minecraft.world.level.block.Blocks.CONCRETE.blue().asItem(), Items.LAPIS_LAZULI, Items.DYE.blue()),
    DyeColor.BLACK to listOf(Items.STAINED_GLASS.black(), Items.WOOL.black(), net.minecraft.world.level.block.Blocks.CONCRETE.black().asItem(), Items.INK_SAC, Items.DYE.black()),
    DyeColor.BROWN to listOf(Items.STAINED_GLASS.brown(), Items.WOOL.brown(), net.minecraft.world.level.block.Blocks.CONCRETE.brown().asItem(), Items.COCOA_BEANS, Items.DYE.brown()),
    DyeColor.RED to listOf(Items.STAINED_GLASS.red(), Items.WOOL.red(), net.minecraft.world.level.block.Blocks.CONCRETE.red().asItem(), Items.DYE.red()),
    DyeColor.LIME to listOf(Items.STAINED_GLASS.lime(), Items.WOOL.lime(), net.minecraft.world.level.block.Blocks.CONCRETE.lime().asItem(), Items.DYE.lime()),
    DyeColor.GREEN to listOf(Items.STAINED_GLASS.green(), Items.WOOL.green(), net.minecraft.world.level.block.Blocks.CONCRETE.green().asItem(), Items.DYE.green()),
    DyeColor.YELLOW to listOf(Items.STAINED_GLASS.yellow(), Items.WOOL.yellow(), net.minecraft.world.level.block.Blocks.CONCRETE.yellow().asItem(), Items.DYE.yellow()),
    DyeColor.ORANGE to listOf(Items.STAINED_GLASS.orange(), Items.WOOL.orange(), net.minecraft.world.level.block.Blocks.CONCRETE.orange().asItem(), Items.DYE.orange()),
    DyeColor.MAGENTA to listOf(Items.STAINED_GLASS.magenta(), Items.WOOL.magenta(), net.minecraft.world.level.block.Blocks.CONCRETE.magenta().asItem(), Items.DYE.magenta()),
    DyeColor.CYAN to listOf(Items.STAINED_GLASS.cyan(), Items.WOOL.cyan(), net.minecraft.world.level.block.Blocks.CONCRETE.cyan().asItem(), Items.DYE.cyan()),
    DyeColor.PINK to listOf(Items.STAINED_GLASS.pink(), Items.WOOL.pink(), net.minecraft.world.level.block.Blocks.CONCRETE.pink().asItem(), Items.DYE.pink()),
    DyeColor.GRAY to listOf(Items.STAINED_GLASS.gray(), Items.WOOL.gray(), net.minecraft.world.level.block.Blocks.CONCRETE.gray().asItem(), Items.DYE.gray()),
    DyeColor.LIGHT_GRAY to listOf(Items.STAINED_GLASS.lightGray(), Items.WOOL.lightGray(), net.minecraft.world.level.block.Blocks.CONCRETE.lightGray().asItem(), Items.DYE.lightGray()),
    DyeColor.PURPLE to listOf(Items.STAINED_GLASS.purple(), Items.WOOL.purple(), net.minecraft.world.level.block.Blocks.CONCRETE.purple().asItem(), Items.DYE.purple())
)
