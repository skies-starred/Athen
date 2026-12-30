@file:Suppress("ObjectPrivatePropertyName", "Unused")

package foo.starred.athen.modules.impl.render.radial.ui.components

import com.mojang.blaze3d.platform.InputConstants
import foo.starred.athen.modules.impl.render.radial.actions.IAction
import foo.starred.athen.modules.impl.render.radial.ui.editor.RadialEditor
import foo.starred.cascade.animation.extension.impl.animate
import foo.starred.cascade.animation.interpolator.easing.impl.EaseOutEasingInterpolator
import foo.starred.cascade.constraints.base.ISizeConstraint
import foo.starred.cascade.constraints.impl.data.PositionAlignment
import foo.starred.cascade.constraints.impl.position.AlignPositionConstraint
import foo.starred.cascade.constraints.impl.position.CenterPositionConstraint
import foo.starred.cascade.constraints.impl.position.FixedPositionConstraint
import foo.starred.cascade.constraints.impl.size.FillSizeConstraint
import foo.starred.cascade.constraints.impl.size.FixedSizeConstraint
import foo.starred.cascade.constraints.impl.size.MixedSizeConstraint
import foo.starred.cascade.constraints.impl.size.PercentSizeConstraint
import foo.starred.cascade.effects.impl.OutlineEffect
import foo.starred.cascade.events.impl.FocusEvent
import foo.starred.cascade.events.impl.MouseEvent
import foo.starred.cascade.graphics.geometry.CascadeGeometricColor
import foo.starred.cascade.graphics.geometry.CascadeGeometricOffset
import foo.starred.cascade.graphics.geometry.CascadeGeometricRadius
import foo.starred.cascade.primitives.base.impl.IPrimitiveElement
import foo.starred.cascade.primitives.impl.ContainerPrimitive
import foo.starred.cascade.primitives.impl.ContainerPrimitive.Companion.container
import foo.starred.cascade.primitives.impl.RectanglePrimitive.Companion.rectangle
import foo.starred.cascade.primitives.impl.RoundedRectanglePrimitive
import foo.starred.cascade.primitives.impl.RoundedRectanglePrimitive.Companion.roundedRectangle
import foo.starred.cascade.primitives.impl.TextPrimitive
import foo.starred.cascade.primitives.impl.TextPrimitive.Companion.text
import foo.starred.cascade.wrappers.text.impl.CascadeTextWrapper
import foo.starred.konfig.theme.impl.catppuccin.MochaColorScheme
import foo.starred.konfig.ui.component.AbstractTextFieldComponent.Companion.field
import foo.starred.kontext.api.format.extension.color.brighten
import foo.starred.kontext.api.format.extension.component.literal
import kotlin.time.Duration.Companion.milliseconds

class RadialForm(mid: ContainerPrimitive) {
    private val list = mutableListOf<RoundedRectanglePrimitive>()
    private val outlines = mutableListOf<OutlineEffect>()
    private val texts = mutableListOf<TextPrimitive>()

    var name: RadialInput
        private set
    var item: RadialInput
        private set
    var value: RadialInput
        private set
    var texture: RadialInput
        private set

    var box0: ContainerPrimitive
        private set
    var box1: ContainerPrimitive
        private set
    var text0: TextPrimitive
        private set

    init {
        val main = rectangle {
            size = FillSizeConstraint()
            position = FixedPositionConstraint(0, 0)
            color = CascadeGeometricColor(MochaColorScheme.Base.argb)
            interact = false

            effect(OutlineEffect {
                color = CascadeGeometricColor(MochaColorScheme.Surface0.argb)
            })

            attach(mid)

            adopt(text {
                wrapper = CascadeTextWrapper
                text = "Edit Slot".literal()
                textSize = 10.5f
                color = CascadeGeometricColor(MochaColorScheme.Text.argb)
                position = FixedPositionConstraint(12, 10)
            })

            adopt(rectangle {
                size = MixedSizeConstraint(PercentSizeConstraint(95f, 0f), FixedSizeConstraint(0, 1))
                position = FixedPositionConstraint(12, 26)
                color = CascadeGeometricColor(MochaColorScheme.Surface0.argb)
                interact = false
            })

            adopt(text {
                wrapper = CascadeTextWrapper
                text = "Name".literal()
                textSize = 9f
                color = CascadeGeometricColor(MochaColorScheme.Subtext0.argb)
                position = FixedPositionConstraint(12, 34)
            })

            adopt(text {
                wrapper = CascadeTextWrapper
                text = "Item ID".literal()
                textSize = 9f
                color = CascadeGeometricColor(MochaColorScheme.Subtext0.argb)
                position = FixedPositionConstraint(12, 74)
            })

            adopt(text {
                wrapper = CascadeTextWrapper
                text = "Action".literal()
                textSize = 9f
                color = CascadeGeometricColor(MochaColorScheme.Subtext0.argb)
                position = FixedPositionConstraint(12, 114)
            })
        }

        name = RadialInput(main) {
            size = MixedSizeConstraint(PercentSizeConstraint(94f, 0f), FixedSizeConstraint(0, 20))
            position = FixedPositionConstraint(12, 48)
            placeholder = "Slot name..."

            change {
                RadialEditor.sync()
            }

            commit {
                RadialEditor.commit()
                RadialEditor.unfocus()
            }
        }

        item = RadialInput(main) {
            size = MixedSizeConstraint(PercentSizeConstraint(94f, 0f), FixedSizeConstraint(0, 20))
            position = FixedPositionConstraint(12, 88)
            placeholder = "minecraft:barrier..."

            change {
                RadialEditor.sync()
            }

            commit {
                RadialEditor.commit()
                RadialEditor.unfocus()
            }
        }

        val box2 = container {
            size = MixedSizeConstraint(PercentSizeConstraint(94f, 0f), FixedSizeConstraint(0, 20))
            position = FixedPositionConstraint(12, 128)

            attach(main)
        }

        val list1 = IAction.all()
        for ((i0, act0) in list1.withIndex()) {
            list.add(roundedRectangle {
                size = FixedSizeConstraint(58, 18)
                position = FixedPositionConstraint(i0 * 62, 0)
                color = CascadeGeometricColor(MochaColorScheme.Surface1.argb)
                radius = CascadeGeometricRadius(4f)

                effect(OutlineEffect {
                    color = CascadeGeometricColor(MochaColorScheme.Overlay0.argb)
                }.also { outlines.add(it) })

                on<MouseEvent.Press> {
                    if (button != InputConstants.MOUSE_BUTTON_LEFT) return@on

                    RadialEditor.type = act0.id
                    RadialEditor.commit()
                    buttons()
                    cancel()
                    fn()
                }

                attach(box2)
                adopt(text {
                    wrapper = CascadeTextWrapper
                    text = act0.name.literal()
                    textSize = 8.5f
                    color = CascadeGeometricColor(MochaColorScheme.Text.argb)
                    position = CenterPositionConstraint()
                }.also { texts.add(it) })
            })
        }

        box0 = container {
            size = MixedSizeConstraint(PercentSizeConstraint(94f, 0f), FixedSizeConstraint(0, 36))
            position = FixedPositionConstraint(12, 154)

            attach(main)
        }

        text0 = text {
            wrapper = CascadeTextWrapper
            text = "Value".literal()
            textSize = 9f
            color = CascadeGeometricColor(MochaColorScheme.Subtext0.argb)
            position = FixedPositionConstraint(0, 0)

            attach(box0)
        }

        value = RadialInput(box0) {
            size = MixedSizeConstraint(PercentSizeConstraint(100f, 0f), FixedSizeConstraint(0, 20))
            position = FixedPositionConstraint(0, 14)
            placeholder = "Action value..."

            change {
                RadialEditor.commit()
            }

            commit {
                RadialEditor.commit()
                RadialEditor.unfocus()
            }
        }

        box1 = container {
            size = MixedSizeConstraint(PercentSizeConstraint(94f, 0f), FixedSizeConstraint(0, 72))
            position = FixedPositionConstraint(12, 194)

            attach(main)
            adopt(text {
                wrapper = CascadeTextWrapper
                text = "Texture".literal()
                textSize = 9f
                color = CascadeGeometricColor(MochaColorScheme.Subtext0.argb)
                position = FixedPositionConstraint(0, 0)
            })

            adopt(text {
                wrapper = CascadeTextWrapper
                text = "- Run /athen toggle textureCopy".literal()
                textSize = 8f
                color = CascadeGeometricColor(MochaColorScheme.Overlay0.argb)
                position = FixedPositionConstraint(0, 38)
            })

            adopt(text {
                wrapper = CascadeTextWrapper
                text = "- Hover over the skull you want the texture of".literal()
                textSize = 8f
                color = CascadeGeometricColor(MochaColorScheme.Overlay0.argb)
                position = FixedPositionConstraint(0, 48)
            })

            adopt(text {
                wrapper = CascadeTextWrapper
                text = "- Press S to copy to clipboard".literal()
                textSize = 8f
                color = CascadeGeometricColor(MochaColorScheme.Overlay0.argb)
                position = FixedPositionConstraint(0, 58)
            })
        }

        texture = RadialInput(box1) {
            size = MixedSizeConstraint(PercentSizeConstraint(100f, 0f), FixedSizeConstraint(0, 20))
            position = FixedPositionConstraint(0, 14)
            placeholder = "Skin texture value..."

            change {
                item.value = "player_head"
                RadialEditor.sync()
            }

            commit {
                RadialEditor.commit()
                RadialEditor.unfocus()
            }
        }
    }

    fun buttons() {
        val list1 = IAction.all()
        val i1 = RadialEditor.type

        for ((k, v) in list.withIndex()) {
            val b0 = i1 == (list1.getOrNull(k)?.id ?: continue)

            v.color = CascadeGeometricColor(if (b0) MochaColorScheme.Lavender.argb.brighten(0.9f) else MochaColorScheme.Surface1.argb)
            outlines.getOrNull(k)?.color = CascadeGeometricColor(if (b0) MochaColorScheme.Lavender.argb.brighten(0.6f) else MochaColorScheme.Overlay0.argb)
            texts.getOrNull(k)?.color = CascadeGeometricColor(if (b0) MochaColorScheme.Crust.argb else MochaColorScheme.Text.argb)
        }
    }

    fun fn() {
        buttons()
        val i0 = RadialEditor.type
        text0.text = (IAction.all().firstOrNull { it.id == i0 }?.name?.takeIf { it != "None" } ?: "Value").literal()
    }

    class RadialInput(parent: IPrimitiveElement<*>, block: RadialInput.() -> Unit) : RoundedRectanglePrimitive() {
        private val input = field {
            position = AlignPositionConstraint(PositionAlignment.START, PositionAlignment.CENTER)
            offset = CascadeGeometricOffset(6f, 0f)
            textSize = 9.5f
            size = object : ISizeConstraint {
                override fun _width(element: IPrimitiveElement<*>, parent: IPrimitiveElement<*>): Float {
                    return (parent.width - 12f).coerceAtLeast(0f)
                }

                override fun _height(element: IPrimitiveElement<*>, parent: IPrimitiveElement<*>): Float {
                    return 12f
                }
            }
        }

        var value: String
            get() = input.value
            set(next) {
                input.sync(next)
            }

        var placeholder: String
            get() = input.placeholder
            set(next) {
                input.placeholder = next
            }

        init {
            color = CascadeGeometricColor(MochaColorScheme.Surface0.argb)
            radius = CascadeGeometricRadius(4f)

            effect(OutlineEffect {
                color = CascadeGeometricColor(MochaColorScheme.Surface1.argb)
                inset = false
            })

            on<MouseEvent.Move.Enter> {
                if (input.editing) return@on

                animate(120.milliseconds, EaseOutEasingInterpolator) {
                    ::color to CascadeGeometricColor(MochaColorScheme.Surface1.argb)
                }
            }

            on<MouseEvent.Move.Exit> {
                if (input.editing) return@on

                animate(120.milliseconds, EaseOutEasingInterpolator) {
                    ::color to CascadeGeometricColor(MochaColorScheme.Surface0.argb)
                }
            }

            on<MouseEvent.Press> {
                if (button != InputConstants.MOUSE_BUTTON_LEFT) return@on

                input.post(MouseEvent.Press(x, y, button, input))
                cancel()
            }

            input.on<FocusEvent.Gain> {
                animate(150.milliseconds, EaseOutEasingInterpolator) {
                    ::color to CascadeGeometricColor(MochaColorScheme.Surface1.argb)

                    effect<OutlineEffect> {
                        ::color to CascadeGeometricColor(MochaColorScheme.Lavender.argb)
                    }
                }
            }

            input.on<FocusEvent.Lose> {
                animate(150.milliseconds, EaseOutEasingInterpolator) {
                    ::color to CascadeGeometricColor(if (hovered) MochaColorScheme.Surface1.argb else MochaColorScheme.Surface0.argb)

                    effect<OutlineEffect> {
                        ::color to CascadeGeometricColor(MochaColorScheme.Surface1.argb)
                    }
                }
            }

            adopt(input)
            attach(parent)
            apply(block)
        }

        fun change(listener: () -> Unit) {
            input.change {
                if (input.editing) listener()
            }
        }

        fun commit(listener: () -> Unit) {
            input.commit {
                listener()
            }
        }
    }
}
