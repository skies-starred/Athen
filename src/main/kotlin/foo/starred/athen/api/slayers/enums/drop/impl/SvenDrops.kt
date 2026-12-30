@file:Suppress("Unused")

package foo.starred.athen.api.slayers.enums.drop.impl

import foo.starred.athen.api.slayers.enums.drop.base.ISlayerDrop
import foo.starred.athen.api.slayers.enums.drop.base.ISlayerDropParser
import foo.starred.athen.api.slayers.enums.drop.data.SlayerDropChance
import foo.starred.athen.api.slayers.enums.drop.data.SlayerDropGrade
import foo.starred.athen.api.slayers.enums.drop.data.SlayerDropParserType
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items

enum class SvenDrops(
    override val display: String,
    override val item: Item,
    override val grade: SlayerDropGrade,
    override val drop: SlayerDropChance,
    override val parser: SlayerDropParserType = SlayerDropParserType.ITEM_ID,
    override val str2: String? = null,
    override val display2: String = display
) : ISlayerDrop {
    WOLF_TOOTH("Wolf Tooth", Items.GHAST_TEAR, SlayerDropGrade.GUARANTEED, SlayerDropChance(null, 100.0)),
    HAMSTER_WHEEL("Hamster Wheel", Items.OAK_TRAPDOOR, SlayerDropGrade.RARE, SlayerDropChance(10_000, 5.0)),
    SPIRIT_RUNE("Spirit Rune I", Items.PLAYER_HEAD, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(200_000, 0.25), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTcxOTUwNDE1NTc5MSwKICAicHJvZmlsZUlkIiA6ICI4YjA2ZmU5ZGNjNjg0NDNmYWNmM2QzODA0NWNkNTMyNiIsCiAgInByb2ZpbGVOYW1lIiA6ICJDYXN0aWVsY3ZyIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2M3MzhiOGFmOGQ3Y2UxYTI2ZGM2ZDQwMTgwYjM1ODk0MDNlMTFlZjM2YTY2ZDdjNDU5MDAzNzczMjgyOTU0MmUiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ=="),
    FURBALL("Furball", Items.PAPER, SlayerDropGrade.EXTRAORDINARY, SlayerDropChance(50_000, 1.0), SlayerDropParserType.ITEM_ID, "FURBALL"),
    ENCHANTMENT_CRITICAL("Critical VI", Items.ENCHANTED_BOOK, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(200_000, 0.25), SlayerDropParserType.ENCHANT, "critical:6", "Enchanted Book (Critical VI)"),
    ENCHANTMENT_BUTCHER("Butcher VI", Items.ENCHANTED_BOOK, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(200_000, 0.25), SlayerDropParserType.ENCHANT, "butcher:6", "Enchanted Book (Butcher VI)"),
    RED_CLAW_EGG("Red Claw Egg", Items.PAPER, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(250_000, 0.2), SlayerDropParserType.ITEM_ID, "RED_CLAW_EGG"),
    SHARD_PARAGON("Paragon Shard", Items.PLAYER_HEAD, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(250_000, 0.2), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTc4MjgzMjk3MzE1NCwKICAicHJvZmlsZUlkIiA6ICJmNjhhMmE2NTNkNjU0NTQ1ODE0ZDg0OWI5NmU0MDllOSIsCiAgInByb2ZpbGVOYW1lIiA6ICJMdWdhdHR1IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzc1YjQ0OTQyMGYzYzE4OTFiZjY2M2MwNjIzZjEyMTBiYmJlMDY2ODY2Y2RjNGM4ZGExY2QxZjljYmZhMWVlZSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"),
    SLAYENT_RING("Slayen't Ring", Items.PAPER, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(333_333, 0.15), SlayerDropParserType.ITEM_ID, "SLAYENT_RING"),
    COUTURE_RUNE("Couture Rune I", Items.PLAYER_HEAD, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(333_333, 0.15), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTcxOTUwMzU0NzI1NywKICAicHJvZmlsZUlkIiA6ICJhNTdmZDE5MGZmM2U0YjBkYTEzMmY2OGUzOTU3ZjViMSIsCiAgInByb2ZpbGVOYW1lIiA6ICJ4SGFubmFoNyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS83MzRmYjMyMDMyMzNlZmJhZTgyNjI4YmQ0ZmNhNzM0OGNkMDcxZTViN2I1MjQwN2YxZDFkMjc5NGUzMTc5OWZmIiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="),
    OVERFLUX_CAPACITOR("Overflux Capacitor", Items.QUARTZ, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(500_000, 0.1)),
    BOWL_OF_FRESH_AIR("Bowl of Fresh Air", Items.PAPER, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(500_000, 0.1), SlayerDropParserType.ITEM_ID, "BOWL_OF_FRESH_AIR"),
    GRIZZLY_BAIT("Grizzly salmon", Items.SALMON, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(500_000, 0.1)),
    GOLDEN_TOOTH("Golden Tooth", Items.GOLD_NUGGET, SlayerDropGrade.RARE, SlayerDropChance(5_000, 10.0)),
    SHARD_PACKMASTER("Packmaster Shard", Items.PLAYER_HEAD, SlayerDropGrade.EXTRAORDINARY, SlayerDropChance(50_000, 1.0), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTc5NDMxODA1MTAwMywKICAicHJvZmlsZUlkIiA6ICJmYjZkM2E5Zjk3MWY0ZTdlYmQ0MjE2Yjk0MjE5NDA3NCIsCiAgInByb2ZpbGVOYW1lIiA6ICJHb2xkZW5BcHBsZUdIRyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lNDAwZGJhY2RhODkzZDRkY2Q2YTFlNzRmZjBkY2Q2MWIwOTE2M2RmMjY0NjlkYjBhOWY4NDY3MzIzMTlkYWMwIiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="),
    EVER_REGENERATING_HEART("Ever Regenerating Heart", Items.PAPER, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(333_333, 0.15), SlayerDropParserType.ITEM_ID, "EVER_REGENERATING_HEART"),
    NATURE_SPIRIT("Nature Spirit", Items.PAPER, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(666_666, 0.075), SlayerDropParserType.ITEM_ID, "NATURE_SPIRIT"),
    POINTY_EYE("Pointy Eye", Items.PAPER, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(666_666, 0.075), SlayerDropParserType.ITEM_ID, "POINTY_EYE"),
    SOUL_OF_THE_OMEGA("Soul of the Omega", Items.PAPER, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(1_666_666, 0.03), SlayerDropParserType.ITEM_ID, "SOUL_OF_THE_OMEGA"),
    PLASMA_NUCLEUS("Plasma Nucleus", Items.DYE.purple(), SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(2_500_000, 0.02)),
    DYE_CELESTE("Celeste Dye", Items.PLAYER_HEAD, SlayerDropGrade.PRAY_RNGESUS, SlayerDropChance(25_000_000, 0.001), SlayerDropParserType.TEXTURE, "ewogICJ0aW1lc3RhbXAiIDogMTc0MTE2MDk5NzIyMywKICAicHJvZmlsZUlkIiA6ICJjZjc4YzFkZjE3ZTI0Y2Q5YTIxYmU4NWQ0NDk5ZWE4ZiIsCiAgInByb2ZpbGVOYW1lIiA6ICJNYXR0c0FybW9yU3RhbmRzIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzgwMjg5MTgxMmE1MmVkNmVkNDM3NjcyYjNlNmIyMTQ0OTViOTY1MTgwMGFlZjg3NTQ0YWM1YmQxOTM3NTgyOTciLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ=="),
    ;

    companion object : ISlayerDropParser<SvenDrops> {
        override val set0: Set<SvenDrops> = entries.filter { it.parser == SlayerDropParserType.ITEM_ID }.toSet()
        override val set1: Set<SvenDrops> = entries.filter { it.parser == SlayerDropParserType.TEXTURE }.toSet()
        override val set2: Set<SvenDrops> = entries.filter { it.parser == SlayerDropParserType.ENCHANT }.toSet()
    }
}