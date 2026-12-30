package foo.starred.athen.config.category

import foo.starred.konfig.dsl.category.base.IKonfigCategory

enum class ConfigCategory(override val display: String) : IKonfigCategory {
    GENERAL("General"),
    RENDER("Render"),
    DUNGEONS("Dungeons"),
    SLAYER("Slayer"),
    KUUDRA("Kuudra")
}
