package foo.starred.athen.compat.vanillahud

import foo.starred.athen.mixin.accessors.GuiGraphicsExtractorAccessor
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.renderer.state.gui.GuiRenderState
import java.lang.invoke.MethodHandle
import java.lang.invoke.MethodHandles
import java.lang.invoke.MethodType
import java.lang.reflect.Field

object VanillaHudCompat {
    private val vanillaHudLoaded: Boolean by lazy {
        FabricLoader.getInstance().isModLoaded("vanillahud")
    }

    private val polyComposeLoaded: Boolean by lazy {
        FabricLoader.getInstance().isModLoaded("polycompose")
    }

    private val gnetumLoaded: Boolean by lazy {
        FabricLoader.getInstance().isModLoaded("gnetum")
    }

    private val hudCaptureCapturing: MethodHandle? by lazy {
        if (!vanillaHudLoaded) return@lazy null
        runCatching {
            val lookup = MethodHandles.publicLookup()
            val hudCaptureClass = Class.forName("org.polyfrost.vanillahud.render.HudCapture")
            val instance = hudCaptureClass.getField("INSTANCE").get(null)
            lookup.findVirtual(
                hudCaptureClass,
                "getCapturing",
                MethodType.methodType(Boolean::class.javaPrimitiveType)
            ).bindTo(instance)
        }.getOrNull()
    }

    private val hotbarDrawnAsVanilla: MethodHandle? by lazy {
        if (!vanillaHudLoaded) return@lazy null
        runCatching {
            val lookup = MethodHandles.publicLookup()
            val hudsClass = Class.forName("org.polyfrost.vanillahud.hud.Huds")
            val hotbarHudClass = Class.forName("org.polyfrost.vanillahud.hud.HotbarHud")
            val hudsInstance = hudsClass.getField("INSTANCE").get(null)
            val hotbar = lookup.findVirtual(
                hudsClass,
                "getHotbar",
                MethodType.methodType(hotbarHudClass)
            ).bindTo(hudsInstance).invoke()
            lookup.findVirtual(
                hotbarHudClass,
                "isDrawnAsVanilla",
                MethodType.methodType(Boolean::class.javaPrimitiveType)
            ).bindTo(hotbar)
        }.getOrNull()
    }

    private val polyComposeStackedField: Field? by lazy {
        if (!polyComposeLoaded) return@lazy null
        runCatching {
            GuiRenderState::class.java.getDeclaredField("polycompose\$stacked").apply {
                isAccessible = true
            }
        }.getOrNull()
    }

    private val gnetumRenderingField: Field? by lazy {
        if (!gnetumLoaded) return@lazy null
        runCatching {
            Class.forName("me.decce.gnetum.Gnetum").getField("rendering")
        }.getOrNull()
    }

    @JvmStatic
    fun isCapturing(): Boolean {
        val handle = hudCaptureCapturing ?: return false
        return runCatching { handle.invoke() == true }.getOrDefault(false)
    }

    @JvmStatic
    fun isHotbarCaptured(): Boolean {
        val handle = hotbarDrawnAsVanilla ?: return false
        return runCatching { handle.invoke() == false }.getOrDefault(false)
    }

    @JvmStatic
    fun isPolyComposeStacking(graphics: GuiGraphicsExtractor): Boolean {
        val field = polyComposeStackedField ?: return false
        return runCatching {
            val state = (graphics as GuiGraphicsExtractorAccessor).guiRenderState()
            field.getInt(state) >= 0
        }.getOrDefault(false)
    }

    @JvmStatic
    fun isGnetumRendering(): Boolean {
        val field = gnetumRenderingField ?: return false
        return runCatching { field.getBoolean(null) }.getOrDefault(false)
    }

    @JvmStatic
    fun shouldSubmitDirect(graphics: GuiGraphicsExtractor): Boolean {
        return isPolyComposeStacking(graphics) || isGnetumRendering()
    }
}
