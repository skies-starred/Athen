package foo.starred.athen.modules.impl.general

import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.config.dsl.impl.category.ConfigCategory
import foo.starred.athen.events.LocationEvent
import foo.starred.athen.modules.Module
import foo.starred.kontext.abstraction.chat.command.MinecraftCommands
import net.hypixel.data.type.GameType

@LoadableAthenModule
object AutoJoinSkyBlock : Module(
    "Auto join skyblock",
    "Automatically joins skyblock when you join Hypixel!",
    ConfigCategory.GENERAL
) {
    private var handled = false

    init {
        on<LocationEvent.Hypixel.Server> {
            if (handled) return@on
            handled = true

            if (type == GameType.SKYBLOCK) return@on
            MinecraftCommands.client("skyblock")
        }

        on<LocationEvent.Server.Disconnect> {
            handled = false
        }
    }
}
