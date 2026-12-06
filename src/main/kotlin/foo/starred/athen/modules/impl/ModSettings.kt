package foo.starred.athen.modules.impl

import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.config.ui.ConfigUI
import foo.starred.athen.events.InputEvent
import foo.starred.athen.modules.Module
import foo.starred.kontext.abstraction.gui.MinecraftGui

@LoadableAthenModule
object ModSettings : Module(
    "Mod settings",
    "Toggles for a lot of the internal stuff in the mod!",
    ConfigCategory.GENERAL
) {
    @JvmStatic
    val disableTickCulling by config.switch("Disable tick culling", true).description("Disabling this may break slayer features!")

    @JvmStatic
    val commandConfig by config.switch("\'/athen\' opens config")

    private val openConfig by config.keybind("Open config keybind")

    @JvmStatic
    val openMessage by config.switch("Config open message", true).description("Sends a helpful chat message when opening the config. Feel free to disable this as a Regular user!")

    @JvmStatic
    val priceFetch = config.slider("Price re-fetch", 10, 5, 60, "minutes").unique("priceFetch")

    @JvmStatic
    val hideGuis by config.switch("Hide GUIs in F1", true)

    @JvmStatic
    val calculator by config.switch("Enable \"/calc\"", true).description("You will need to restart your game after toggling this option!")

    @JvmStatic
    val location = config.switch("Share slayer bosses", true).description("Share spawned slayer bosses with nearby players using Athen via WebSocket.").unique("shareSlayer")

    init {
        on<InputEvent.Keyboard.Press> {
            if (MinecraftGui.screen != null) return@on
            if (keyEvent.key != openConfig.value) return@on

            ConfigUI.open()
        }
    }
}
