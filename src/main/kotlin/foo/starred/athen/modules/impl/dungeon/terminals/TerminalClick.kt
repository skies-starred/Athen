@file:Suppress("ObjectPrivatePropertyName")

package foo.starred.athen.modules.impl.dungeon.terminals

import com.mojang.blaze3d.platform.InputConstants
import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.api.dungeon.terminals.TerminalAPI
import foo.starred.athen.api.scheduling.Scheduler
import foo.starred.athen.config.category.ConfigCategory
import foo.starred.athen.events.DungeonEvent
import foo.starred.athen.events.GuiEvent
import foo.starred.athen.modules.Module
import foo.starred.cascade.graphics.extensions.circle.circle
import foo.starred.cascade.graphics.extensions.stroke.stroke
import foo.starred.kbus.extensions.runWhen
import foo.starred.konfig.theme.impl.catppuccin.MochaColorScheme
import foo.starred.kontext.abstraction.input.impl.MouseInputState
import foo.starred.kontext.api.data.Observable
import org.joml.Matrix3x2f
import kotlin.time.Duration.Companion.seconds

@LoadableAthenModule
object TerminalClick : Module(
    "Terminal click",
    "Lines between when you clicked the mouse button in terminals",
    ConfigCategory.DUNGEONS
) {
    private data class Click(val x: Float, val y: Float, val button: Int)
    private val clicks = mutableListOf<Click>()
    private var render = Observable(true)

    private val radius by config.slider("Radius", 4, 1, 10)
    private val thickness by config.slider("Thickness", 2, 1, 10)
    private val `color$mouse$left` by config.colorPicker("Left mouse color", MochaColorScheme.Lavender.argb)
    private val `color$mouse$right` by config.colorPicker("Right mouse color", MochaColorScheme.Peach.argb)

    init {
        on<GuiEvent.Input.Mouse.Press> {
            clicks.add(Click(MouseInputState.Position.Scaled.x, MouseInputState.Position.Scaled.y, keyEvent.button()))
        }.runWhen(TerminalAPI.opened)

        on<GuiEvent.Render.Any.Post> {
            val cs = clicks.toList()
            if (cs.isEmpty()) return@on

            val pose = Matrix3x2f(graphics.pose())
            val scissor = graphics.scissorStack.peek()

            for (i in 0 until cs.size - 1) {
                val c1 = cs[i]
                val c2 = cs[i + 1]
                val color = (if (c1.button == InputConstants.MOUSE_BUTTON_LEFT) `color$mouse$left` else `color$mouse$right`)

                graphics.stroke(c1.x, c1.y, c2.x, c2.y, color, thickness.toFloat(), false, pose, scissor)
            }

            for (c in cs) {
                val color = (if (c.button == InputConstants.MOUSE_BUTTON_LEFT) `color$mouse$left` else `color$mouse$right`)
                graphics.circle(c.x, c.y, radius.toFloat(), color, pose, scissor)
            }
        }.runWhen(render)

        on<DungeonEvent.Terminal.Close> {
            render.value = true

            Scheduler.schedule(4.seconds) {
                reset()
            }
        }

        on<DungeonEvent.Terminal.Open> {
            reset()
        }
    }

    private fun reset() {
        render.value = false
        clicks.clear()
    }
}
