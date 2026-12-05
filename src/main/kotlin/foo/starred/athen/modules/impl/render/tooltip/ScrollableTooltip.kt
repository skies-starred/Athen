@file:Suppress("ObjectPrivatePropertyName", "ObjectPropertyName", "Unused")

package foo.starred.athen.modules.impl.render.tooltip

import com.mojang.blaze3d.platform.InputConstants
import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.api.scheduling.Scheduler
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.events.GuiEvent
import foo.starred.athen.modules.Module
import foo.starred.kontext.abstraction.input.impl.GenericInputState
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner
import net.minecraft.resources.Identifier

//? if >= 26.4 {
/*import net.minecraft.client.gui.GuiPipeline
*///?} else {
import net.minecraft.client.renderer.RenderPipelines
//?}

@LoadableAthenModule
object ScrollableTooltip : Module(
    "Scrollable tooltip",
    "Allows you to scroll tooltips. Does nothing if \"CustomTooltip\" is enabled!",
    ConfigCategory.RENDER
) {
    private val horizontal by config.switch("Horizontal", true)
    private val `horizontal$key` by config.keybind("Horizontal keybind", InputConstants.KEY_LSHIFT)
    private val `horizontal$speed` by config.slider("Horizontal speed", 8, 1, 20, "pixels")

    private val vertical by config.switch("Vertical", true)
    private val `vertical$place` by config.switch("Vertical in place", true)
    private val `vertical$speed` by config.slider("Vertical speed", 8, 1, 20, "pixels")

    private val scale by config.switch("Scale tooltip")
    private val `scale$key` by config.keybind("Scale keybind", InputConstants.KEY_LCONTROL)
    private val `scale$dynamic` by config.switch("Dynamic scale", true).description("Dynamic scale automatically scales the tooltip to fit on your screen!")

    private val reset by config.switch("Reset on hover")

    private val background = Identifier.withDefaultNamespace("tooltip/background")
    private val frame = Identifier.withDefaultNamespace("tooltip/frame")

    private var last: Int = 0

    private var xo: Double = 0.0
    private var yo: Double = 0.0
    private var mss: Double = 0.0

    private var sc: Double = 1.0

    init {
        on<GuiEvent.Slots.Input.Hover> {
            if (reset) reset()
        }

        on<GuiEvent.Close.Any> {
            reset()
        }

        on<GuiEvent.Input.Mouse.Scroll> {
            if (last != Scheduler.ticks.client) {
                return@on
            }

            if (scale && GenericInputState.pressed(`scale$key`)) {
                sc = (sc + amount * 0.1).coerceIn(0.5, 3.0)
                return@on
            }

            if (horizontal && GenericInputState.pressed(`horizontal$key`)) {
                xo += amount * `horizontal$speed`
                return@on
            }

            if (vertical) {
                val n = (yo + amount * `vertical$speed`).coerceAtLeast(mss)
                yo = if (yo != 0.0 && (n > 0) != (yo > 0)) 0.0 else n
            }
        }
    }

    @JvmStatic
    fun GuiGraphicsExtractor.fn(font: Font, components: List<ClientTooltipComponent>, x: Int, y: Int, positioner: ClientTooltipPositioner, background: Identifier?) {
        var i = 0
        var j = if (components.size == 1) -2 else 0

        last = Scheduler.ticks.client

        for (c in components) {
            val k = c.getWidth(font)
            if (k > i) i = k
            j += c.getHeight(font)
        }

        val v = positioner.positionTooltip(guiWidth(), guiHeight(), x, y, i, j)
        val n = v.x()
        val o = if (j + 8 < guiHeight() - 40) v.y().coerceIn(20, guiHeight() - 20 - j - 8) else 20

        val mh = minOf(j + 8, guiHeight() - 20 - o).coerceAtLeast(0)
        mss = if (`vertical$place`) -j.toDouble() else Double.NEGATIVE_INFINITY
        yo = yo.coerceIn(mss, if (`vertical$place`) j.toDouble() else Double.POSITIVE_INFINITY)

        val pose = pose()

        pose.pushMatrix()

        val s = if (scale) (if (`scale$dynamic` && j + 8 > mh) (mh.toFloat() / (j + 8)).coerceIn(0.5f, 1f) else sc.toFloat()) else 1f
        pose.translate((n - 4).toFloat(), (o - 4).toFloat())
        pose.scale(s, s)
        pose.translate(-(n - 4).toFloat(), -(o - 4).toFloat())
        pose.translate(xo.toFloat(), if (!`vertical$place`) yo.toFloat() else 0f)

        val bh = (if (yo > 0) mh - yo.toInt() else j + yo.toInt() + 8).coerceIn(0, guiHeight() - 20 - o)
        //~ if >= 26.4 'RenderPipelines.GUI_TEXTURED' -> 'GuiPipeline.TEXTURED'
        blitSprite(RenderPipelines.GUI_TEXTURED, fn0(background), n - 12, o - 12, i + 24, (if (`vertical$place`) bh - 8 else j) + 24)

        val b = `vertical$place`
        val l = components.withIndex()
        if (b) enableScissor(n - 4, o - 4, n - 4 + i + 8, o - 4 + bh)

        val a = if (b) o + yo.toInt().coerceAtMost(0) else o
        var p = a
        for ((i, c) in l) {
            c.extractText(this, font, n, p)
            p += c.getHeight(font) + if (i == 0) 2 else 0
        }

        p = a
        for ((io, c) in l) {
            c.extractImage(font, n, p, i, j, this)
            p += c.getHeight(font) + if (io == 0) 2 else 0
        }

        if (b) disableScissor()

        //~ if >= 26.4 'RenderPipelines.GUI_TEXTURED' -> 'GuiPipeline.TEXTURED'
        blitSprite(RenderPipelines.GUI_TEXTURED, fn1(background), n - 12, o - 12, i + 24, (if (`vertical$place`) bh - 8 else j) + 24)
        pose.popMatrix()
    }

    private fun reset() {
        xo = 0.0
        yo = 0.0
        sc = 1.0
        mss = 0.0
    }

    private fun fn0(r: Identifier?): Identifier {
        return r?.withPath { "tooltip/${it}_background" } ?: background
    }

    private fun fn1(r: Identifier?): Identifier {
        return r?.withPath { "tooltip/${it}_frame" } ?: frame
    }
}
