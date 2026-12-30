package foo.starred.athen.config.impl

import foo.starred.athen.Athen
import foo.starred.konfig.config.AbstractKonfig
import foo.starred.konfig.theme.data.KonfigThemeData
import foo.starred.konfig.theme.impl.catppuccin.MochaColorScheme
import net.minecraft.resources.Identifier

object AthenConfig : AbstractKonfig(
    Athen.Data.name,
    Athen.Data.id,
    Athen.Data.Version.current
) {
    override val icon: Identifier = Identifier.fromNamespaceAndPath(Athen.Data.id, "icon.png")
    override val theme: KonfigThemeData = KonfigThemeData.mocha(MochaColorScheme.Mauve)

    init {
        link("Discord", Athen.Data.discord)
        link("Patreon", "https://patreon.com/starredskies")
    }
}
