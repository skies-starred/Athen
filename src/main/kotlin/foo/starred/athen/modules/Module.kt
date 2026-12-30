@file:Suppress("PropertyName")

package foo.starred.athen.modules

import foo.starred.athen.annotations.impl.AthenModuleScope
import foo.starred.athen.config.category.ConfigCategory
import foo.starred.athen.config.impl.AthenConfig
import foo.starred.athen.events.PacketEvent
import foo.starred.athen.events.core.AthenEvent
import foo.starred.kbus.data.node.KBusNode
import foo.starred.kbus.extensions.runWhen
import foo.starred.konfig.module.KonfigModule
import foo.starred.kontext.api.data.Observable
import foo.starred.kontext.api.data.Observable.Companion.and
import net.minecraft.network.protocol.Packet

open class Module(
    name: String,
    description: String,
    category: ConfigCategory,
    default: Boolean = false
) : KonfigModule(AthenConfig, name, description, category, default) {
    private val _location: Observable<Boolean> = AthenModuleScope.get(this::class)

    override val observable: Observable<Boolean> = super.observable and _location

    protected inline fun <reified T : AthenEvent> on(priority: Int = 0, noinline handler: T.() -> Unit): KBusNode<*> {
        return foo.starred.athen.events.core.on<T>(priority, handler).runWhen(observable)
    }

    protected inline fun <reified E : PacketEvent, reified P : Packet<*>> on(priority: Int = 0, noinline handler: P.(E) -> Unit): KBusNode<*> {
        return foo.starred.athen.events.core.on<E, P>(priority, handler).runWhen(observable)
    }
}
