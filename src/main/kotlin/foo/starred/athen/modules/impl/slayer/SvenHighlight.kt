@file:Suppress("ObjectPrivatePropertyName")

package foo.starred.athen.modules.impl.slayer

import foo.starred.athen.annotations.impl.AthenModuleScope
import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.api.skyblock.entity.duck.EntityDuck.Companion.attachedStripped
import foo.starred.athen.api.skyblock.entity.duck.EntityDuck.Companion.parent
import foo.starred.athen.api.slayers.enums.tier.SlayerTier
import foo.starred.athen.api.slayers.enums.type.impl.SlayerBoss
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.config.theme.impl.catppuccin.MochaColorScheme
import foo.starred.athen.events.EntityEvent
import foo.starred.athen.events.LocationEvent
import foo.starred.athen.events.PacketEvent
import foo.starred.athen.events.SlayerEvent
import foo.starred.athen.events.WorldRenderEvent
import foo.starred.athen.modules.Module
import foo.starred.kbus.extensions.runWhen
import foo.starred.kontext.abstraction.client.extension.client
import foo.starred.kontext.api.data.Observable
import foo.starred.kontext.api.entity.extension.renderAABB
import foo.starred.parallax.api.primitives.ParallaxBox
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.animal.wolf.Wolf

@LoadableAthenModule
@AthenModuleScope(skyblock = true)
object SvenHighlight : Module(
    "Sven highlight",
    "Highlights Packmaster Soul and the wolf it possesses",
    ConfigCategory.SLAYER
) {
    private val highlight0 by config.switch("Highlight boss", true)
    private val highlight1 by config.switch("Highlight possessed wolf", true)
    private val color by config.colorPicker("Color", MochaColorScheme.Mauve.argb)
    private val width by config.slider("Line width", 2f, 0f, 10f)

    private val minionRegex = Regex("(?:Warrior|Ranger|Howling|Explosive) Wolf")
    private val spawnerRegex = Regex("'s?\\s+SLAYER BOSS")

    private val active = Observable(false)
    private val vanished = Observable(false)
    private val minions = Reference2IntOpenHashMap<Wolf>().apply { defaultReturnValue(-1) }

    private var boss: Entity? = null
    private var possessed: Wolf? = null
    private var hidden: Long = 0L

    init {
        on<SlayerEvent.Boss.Spawn> {
            if (!slayerInfo.owned) return@on
            if (slayerInfo.type != SlayerBoss.Sven) return@on
            if (slayerInfo.tier != SlayerTier.Five) return@on

            reset()
            boss = entity
            active.value = true
        }

        on<SlayerEvent.Boss.Death> {
            if (!slayerInfo.owned) return@on

            reset()
        }

        on<LocationEvent.Server.Connect> {
            reset()
        }

        on<EntityEvent.Unload> {
            if (entity == boss) {
                reset()
                return@on
            }

            val wolf = entity as? Wolf ?: return@on
            minions.removeInt(wolf)
            if (possessed != wolf) return@on

            possessed = null
            if (boss?.isInvisible == true) vanished.value = true
        }.runWhen(active)

        on<WorldRenderEvent.Extract> {
            val target = boss?.takeIf { it.isAlive } ?: return@on

            if (!target.isInvisible) {
                if (highlight0) {
                    ParallaxBox.frame(target.renderAABB(), color, width, depth = false)
                }

                return@on
            }

            val wolf = possessed?.takeIf { it.isAlive } ?: return@on
            if (!highlight1) return@on

            ParallaxBox.frame(wolf.renderAABB(), color, width, depth = false)
        }.runWhen(active)

        on<EntityEvent.Update.Attach> {
            val wolf = entity.parent as? Wolf ?: return@on
            if (wolf == boss) return@on
            if (!wolf.isAlive) return@on
            if (wolf in minions) return@on

            val lines = wolf.attachedStripped
            if (lines.none { minionRegex.containsMatchIn(it) }) return@on

            val spawner = lines.firstOrNull { spawnerRegex in it }?.substringBefore("'")?.trim() ?: return@on
            if (spawner != client.user.name) return@on

            minions.put(wolf, 0)
        }.runWhen(active)

        on<PacketEvent.Process.Post, ClientboundSetEntityDataPacket> {
            val target = boss ?: return@on
            if (id() != target.id) return@on

            if (!target.isInvisible) {
                possessed = null
                hidden = 0
                vanished.value = false

                for (entry in minions.reference2IntEntrySet()) {
                    entry.setValue(0)
                }

                return@on
            }

            if (hidden != 0L) return@on
            hidden = System.currentTimeMillis()

            if (possessed == null) {
                vanished.value = true
            }
        }.runWhen(active)

        on<PacketEvent.Process.Pre, ClientboundMoveEntityPacket> {
            if (minions.isEmpty()) return@on
            if (!hasPosition()) return@on
            if (System.currentTimeMillis() - hidden <= 300L) return@on

            val wolf = getEntity(client.level ?: return@on) as? Wolf ?: return@on
            val streak = minions.getInt(wolf)
            if (streak == -1) return@on
            if (!wolf.isAlive) return@on
            if (wolf.isInvisible) return@on

            //? if >= 26.3 {
            /*val codec = wolf.positionCodec
            val base = codec.base
            val next = positionDelta.decode(codec).endPosition()
            val x0 = next.x - base.x
            val z0 = next.z - base.z
            val fast = x0 * x0 + z0 * z0 > 0.0484
            *///?} else {
            val fast = xa.toLong() * xa + za.toLong() * za > 812_017L
            //?}

            if (!fast) {
                if (streak != 0) minions.put(wolf, 0)
                return@on
            }

            if (streak == 0) {
                minions.put(wolf, 1)
                return@on
            }

            possessed = wolf
            vanished.value = false
        }.runWhen(vanished)

        on<PacketEvent.Process.Post, ClientboundLevelParticlesPacket> {
            if (minions.isEmpty()) return@on

            //~ if >= 26.3 'particle.type' -> 'particle().type'
            if (particle.type != ParticleTypes.SOUL) return@on

            //~ if >= 26.3 'count' -> 'count()'
            if (count != 2) return@on

            for (wolf in minions.keys) {
                if (!wolf.isAlive) continue
                if (wolf.isInvisible) continue

                //~ if >= 26.3 'wolf.x - x' -> 'wolf.x - x()'
                val x0 = wolf.x - x
                //~ if >= 26.3 '0.5 - y' -> '0.5 - y()'
                val y0 = wolf.y + 0.5 - y
                //~ if >= 26.3 'wolf.z - z' -> 'wolf.z - z()'
                val z0 = wolf.z - z
                if (x0 * x0 + y0 * y0 + z0 * z0 > 1.0) continue

                possessed = wolf
                vanished.value = false
                return@on
            }
        }.runWhen(vanished)
    }

    private fun reset() {
        active.value = false
        vanished.value = false

        boss = null
        possessed = null

        hidden = 0L
        minions.clear()
    }
}
