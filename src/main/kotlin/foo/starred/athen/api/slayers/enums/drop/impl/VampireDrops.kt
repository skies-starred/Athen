@file:Suppress("Unused")

package foo.starred.athen.api.slayers.enums.drop.impl

import foo.starred.athen.api.slayers.enums.drop.base.ISlayerDrop
import foo.starred.athen.api.slayers.enums.drop.base.ISlayerDropParser
import foo.starred.athen.api.slayers.enums.drop.data.SlayerDropChance
import foo.starred.athen.api.slayers.enums.drop.data.SlayerDropGrade
import foo.starred.athen.api.slayers.enums.drop.data.SlayerDropParserType
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items

enum class VampireDrops(
    override val display: String,
    override val item: Item,
    override val grade: SlayerDropGrade,
    override val drop: SlayerDropChance,
    override val parser: SlayerDropParserType = SlayerDropParserType.ITEM_ID,
    override val str2: String? = null,
    override val display2: String = display
) : ISlayerDrop {
    COVEN_SEAL("Coven Seal", Items.NETHER_WART, SlayerDropGrade.GUARANTEED, SlayerDropChance(null, 100.0)),
    ENCHANTED_BOOK_BUNDLE_QUANTUM("Quantum Book Bundle", Items.PLAYER_HEAD, SlayerDropGrade.RARE, SlayerDropChance(2_250, 10.0), SlayerDropParserType.TEXTURE, "eyJ0aW1lc3RhbXAiOjE1MTgyODU4NTc4NDQsInByb2ZpbGVJZCI6IjdkYTJhYjNhOTNjYTQ4ZWU4MzA0OGFmYzNiODBlNjhlIiwicHJvZmlsZU5hbWUiOiJHb2xkYXBmZWwiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2U1YmUyMmI1ZDRhODc1ZDc3ZGYzZjc3MTBmZjQ1NzhlZjI3OTM5YTk2ODRjYmRiM2QzMWQ5NzNmMTY2ODQ5In19fQ=="),
    SOULTWIST_RUNE("Soultwist Rune I", Items.PLAYER_HEAD, SlayerDropGrade.RARE, SlayerDropChance(2_250, 10.0), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTY4MTUxOTM1Mjc5NCwKICAicHJvZmlsZUlkIiA6ICI4N2YzOGM1MWE4Yzc0MmNmYTY2YTgxNWExZTI2NzMzYiIsCiAgInByb2ZpbGVOYW1lIiA6ICJCZWR3YXJzQ3V0aWUiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjVmZmRmYmQ0OTBmYzczMTBkNjFhMWM0YzM1YTRlMGNkMmY5ZmNjYzEyMzljNmE0YmNkN2RlYzA1ZTI1ZWE2NyIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"),
    BUBBA_BLISTER("Bubba Blister", Items.PAPER, SlayerDropGrade.RARE, SlayerDropChance(3_000, 7.5), SlayerDropParserType.ITEM_ID, "BUBBA_BLISTER"),
    CHOCOLATE_CHIP("Chocolate Chip", Items.PAPER, SlayerDropGrade.RARE, SlayerDropChance(3_000, 7.5), SlayerDropParserType.ITEM_ID, "CHOCOLATE_CHIP"),
    GUARDIAN_LUCKY_BLOCK("Guardian Lucky Block", Items.PLAYER_HEAD, SlayerDropGrade.RARE, SlayerDropChance(4_500, 5.0), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTYxNjAxOTE1NDMzNiwKICAicHJvZmlsZUlkIiA6ICI5ZDQyNWFiOGFmZjg0MGU1OWM3NzUzZjc5Mjg5YjMyZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJUb21wa2luNDIiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDZlZjIxYzg1NzVhMzA2OTk5MTQyYjA4MTRmMTYzY2I0MDNlYzBmYTUxYmVjYTgxZGQwNzRiMDJkZmUyNjZhZiIKICAgIH0KICB9Cn0="),
    MCGRUBBER_BURGER("McGrubber's burger", Items.PLAYER_HEAD, SlayerDropGrade.EXTRAORDINARY, SlayerDropChance(9_000, 2.5), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTY1MTE2Mzc3MTMxMCwKICAicHJvZmlsZUlkIiA6ICJkZjY2OWIyOGFmNWE0MTNjODFhNjcwOGQ0ZDIyM2FlNSIsCiAgInByb2ZpbGVOYW1lIiA6ICJsYW5nX3FpbmciLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDMzZGRiOTJjYjZiM2E3OTI4MGI4YmRjZWQ4OTc2YWVhYjEzYTRiZmZlYWVmMmQ0NmQ4MjhiZDkxZGVlMGYzZSIKICAgIH0KICB9Cn0="),
    UNFANGED_VAMPIRE_PART("Unfanged Vampire Part", Items.PLAYER_HEAD, SlayerDropGrade.EXTRAORDINARY, SlayerDropChance(22_500, 1.0), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTcyMDA0MjM0MTc0MiwKICAicHJvZmlsZUlkIiA6ICJhYWZmMDUwYTExOTk0NzM1YjEyNDVlNDk0MGFlZjY4NCIsCiAgInByb2ZpbGVOYW1lIiA6ICJMYXN0SW1tb3J0YWwiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTE4ODNlYjVlNDdjZWVlZDAyMDYzZmI4ZWMwZjc1ODQ3MTdhYzhjNzk1MjFhZTMyY2YwNjA2ZWJjZjc0MGU3MCIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"),
    ENCHANTMENT_ULTIMATE_THE_ONE("The One Book Bundle", Items.PLAYER_HEAD, SlayerDropGrade.EXTRAORDINARY, SlayerDropChance(12_857, 1.75), SlayerDropParserType.TEXTURE, "eyJ0aW1lc3RhbXAiOjE1MTgyODU4NTc4NDQsInByb2ZpbGVJZCI6IjdkYTJhYjNhOTNjYTQ4ZWU4MzA0OGFmYzNiODBlNjhlIiwicHJvZmlsZU5hbWUiOiJHb2xkYXBmZWwiLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2U1YmUyMmI1ZDRhODc1ZDc3ZGYzZjc3MTBmZjQ1NzhlZjI3OTM5YTk2ODRjYmRiM2QzMWQ5NzNmMTY2ODQ5In19fQ=="),
    DYE_SANGRIA("Sangria Dye", Items.PLAYER_HEAD, SlayerDropGrade.RNGESUS_INCARNATE, SlayerDropChance(500_000, 0.02), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTc0MTE2MTQyNTQ3MywKICAicHJvZmlsZUlkIiA6ICIxMTM1Njg1ZTk3ZGE0ZjYyYTliNDQ3MzA0NGFiZjQ0MSIsCiAgInByb2ZpbGVOYW1lIiA6ICJNYXJpb1dsZXMiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTJmYzFiOTgyYTYyMDZhZGI4MDc2MGEyOGNiZWQwYTgzNTAwNjI3NjhhMDQxMDY1MTkwOTNhNGRlMDQ0ODYyOSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"),
    ;

    companion object : ISlayerDropParser<VampireDrops> {
        override val set0: Set<VampireDrops> = entries.filter { it.parser == SlayerDropParserType.ITEM_ID }.toSet()
        override val set1: Set<VampireDrops> = entries.filter { it.parser == SlayerDropParserType.TEXTURE }.toSet()
        override val set2: Set<VampireDrops> = entries.filter { it.parser == SlayerDropParserType.ENCHANT }.toSet()
    }
}