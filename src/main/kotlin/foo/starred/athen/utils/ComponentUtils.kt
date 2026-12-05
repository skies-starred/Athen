package foo.starred.athen.utils

import net.minecraft.network.chat.Component

//? if >= 26.4 {
/*import net.minecraft.network.chat.FormattedText
import net.minecraft.network.chat.Style
import net.minecraft.util.Unit
import java.util.Optional
*///?}

fun Component.flatten(): List<Component> {
    //? if >= 26.4 {
    /*return buildList {
        visitWithoutResult(
            FormattedText.StyledContentConsumer<Unit> { style, contents ->
                if (contents.isNotEmpty()) {
                    add(Component.literal(contents).withStyle(style))
                }
                Optional.empty()
            },
            Style.EMPTY
        )
    }
    *///?} else {
    return toFlatList()
    //?}
}
