

package org.polyfrost.overflowanimations.handler.command.subcommands

import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.network.chat.Component
import org.polyfrost.overflowanimations.OverflowAnimationsConstants

class DebugSubCommand : Command<FabricClientCommandSource> {
    companion object {
        @JvmField
        val UNIT = DebugSubCommand()
    }

    override fun run(context: CommandContext<FabricClientCommandSource>): Int {
        context.getSource().sendFeedback(Component.literal("Version: " + OverflowAnimationsConstants.VERSION))
        context.getSource().sendFeedback(Component.literal("Packed Version: " + OverflowAnimationsConstants.VERSION.packedValue))
        context.getSource().sendFeedback(Component.literal("Is Dev Build: " + OverflowAnimationsConstants.IS_DEVELOPMENT))
        return Command.SINGLE_SUCCESS
    }
}
