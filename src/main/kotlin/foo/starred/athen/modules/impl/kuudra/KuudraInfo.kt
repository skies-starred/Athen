package foo.starred.athen.modules.impl.kuudra

import foo.starred.athen.annotations.impl.AthenModuleScope
import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.api.kuudra.KuudraAPI
import foo.starred.athen.api.kuudra.enums.KuudraTier
import foo.starred.athen.api.location.island.impl.PresetSkyBlockIsland
import foo.starred.athen.api.scheduling.Ticking
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.config.theme.impl.catppuccin.MochaColorScheme
import foo.starred.athen.events.WorldRenderEvent
import foo.starred.athen.modules.Module
import foo.starred.kontext.abstraction.client.extension.client
import foo.starred.kontext.abstraction.text.measurer.MinecraftFontMeasurer
import foo.starred.kontext.abstraction.text.renderer.MinecraftFontRenderer
import foo.starred.kontext.api.entity.extension.renderAABB
import foo.starred.kontext.api.entity.extension.renderVec3
import foo.starred.kontext.api.entity.extension.serverHealth
import foo.starred.kontext.api.format.extension.number.abbreviate
import foo.starred.kontext.api.text.parser.impl.parse
import foo.starred.parallax.api.primitives.ParallaxBox
import foo.starred.parallax.api.primitives.ParallaxText
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.LivingEntity
import kotlin.math.abs

@LoadableAthenModule
@AthenModuleScope(islands = [PresetSkyBlockIsland.KUUDRA])
object KuudraInfo : Module(
    "Kuudra info",
    "Displays information about kuudra and highlights him, nicely :3",
    ConfigCategory.KUUDRA
) {
    private val highlight by config.switch("Highlight", true)
    private val lineWidth by config.slider("Line width", 2f, 1f, 10f)
    private val color by config.colorPicker("Color", MochaColorScheme.Peach.argb)
    private val hpOnKuudra by config.switch("Draw hp on boss", true)

    private val display = Ticking(2) {
        if (!KuudraAPI.inRun) return@Ticking null

        val kuudra = KuudraAPI.kuudra ?: return@Ticking null
        if (!kuudra.isAlive) return@Ticking null

        kuudra.string()
    }

    private val hud by config.hud("Kuudra HP") {
        val example = "<green>46.5m<gray>/<dark_red>240m <red>❤".parse().visualOrderText

        constrain {
            MinecraftFontMeasurer.constrain(example)
        }

        preview {
            MinecraftFontRenderer.extract(graphics, example, 0, 0)
        }

        render {
            if (!KuudraAPI.inRun) return@render
            MinecraftFontRenderer.extract(graphics, display.value ?: return@render, 0, 0)
        }
    }

    init {
        on<WorldRenderEvent.Extract> {
            render()
        }
    }

    private fun LivingEntity.string(): Component {
        val health = serverHealth
        val infernal = KuudraAPI.tier == KuudraTier.INFERNAL && health <= 25_000
        val max = if (infernal) 240_000_000f else 100_000f
        val current = if (infernal) health * 9_600 else health // 240_000_000 / 25_000 = 9_600
        val string = if (infernal) "240M" else "100K"

        val color = when (current / max) {
            in 0.7..1.0 -> "<dark_red>"
            in 0.5..0.7 -> "<red>"
            in 0.3..0.5 -> "<green>"
            else -> "<dark_green>"
        }

        return "$color${current.abbreviate()}<gray>/<dark_red>$string <red>❤".parse()
    }

    private fun render() {
        if (!KuudraAPI.inRun) return
        val kuudra = KuudraAPI.kuudra ?: return

        if (highlight) {
            ParallaxBox.frame(kuudra.renderAABB(), color, lineWidth)
        }

        if (hpOnKuudra) {
            val text = display.value ?: return
            val width = kuudra.bbWidth * 0.5
            val height = kuudra.bbHeight * 0.5

            val vec3 = kuudra.renderVec3().add(0.0, height, 0.0)

            //~ if >= 26.2 'mainCamera' -> 'mainCamera()'
            val offset = client.gameRenderer.mainCamera.position().subtract(vec3)
            val scale = minOf(fn(offset.x, width), fn(offset.y, height), fn(offset.z, width))

            ParallaxText.component(text, vec3.add(offset.scale(scale + 0.1)), increase = true)
        }
    }

    private fun fn(d: Double, b: Double): Double {
        return if (d == 0.0) Double.POSITIVE_INFINITY else b / abs(d)
    }
}
