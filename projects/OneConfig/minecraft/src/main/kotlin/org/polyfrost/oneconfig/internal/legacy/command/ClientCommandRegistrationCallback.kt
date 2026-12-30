

package org.polyfrost.oneconfig.internal.legacy.command

//? if = 1.8.9 {
/*import com.mojang.brigadier.CommandDispatcher
import net.ornithemc.osl.commands.api.client.ClientCommandEvents

/^*
 * Callback for when client commands are registered to the dispatcher.
 *
 * To register some commands, you would register an event listener and implement the callback.
 *
 * See [ClientCommands] for more details and an example.
 ^/
fun interface ClientCommandRegistrationCallback {

    /^*
     * Called when registering client commands.
     *
     * @param dispatcher the command dispatcher to register commands to
     * @param buildContext object exposing access to the game's holders
     ^/
    fun register(dispatcher: CommandDispatcher<FabricClientCommandSource>, buildContext: Any?)

    class Event {
        // OSL's command source implements FabricClientCommandSource through Mixin_OslClientCommandSource
        @Suppress("UNCHECKED_CAST")
        fun register(callback: ClientCommandRegistrationCallback) {
            ClientCommandEvents.REGISTER_COMMANDS.register { commands, _, context ->
                callback.register(commands as CommandDispatcher<FabricClientCommandSource>, context)
            }
        }
    }

    companion object {
        @JvmField val EVENT: Event = Event()
    }
}
*///?}
