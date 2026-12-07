package foo.starred.athen.modules.impl.render

import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.modules.Module

@LoadableAthenModule
object RenderTweaks : Module(
    "Render tweaks",
    "Tweaks Minecraft's rendering!",
    ConfigCategory.RENDER
) {
    private val _nametag by config.switch("Show own nametag", true)
    private val _crosshair by config.switch("Show crosshair in F3", true)

    @JvmStatic
    val nametag: Boolean
        get() = enabled && _nametag

    @JvmStatic
    val crosshair: Boolean
        get() = enabled && _crosshair
}
