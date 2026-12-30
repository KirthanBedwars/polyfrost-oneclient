

package org.polyfrost.overflowanimations.handler.command.subcommands

import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import org.polyfrost.overflowanimations.OverflowAnimations

class OffSubCommand : Command<FabricClientCommandSource> {
    companion object {
        @JvmField
        val UNIT = OffSubCommand()
    }

    override fun run(context: CommandContext<FabricClientCommandSource>): Int {
        val source = context.getSource()
        if (!OverflowAnimations.isEnabled()) {
            source.sendFeedback(Component.literal("Mod is already disabled!").withStyle(ChatFormatting.YELLOW))
        } else {
            source.sendFeedback(Component.literal("Mod disabled.").withStyle(ChatFormatting.RED))
            OverflowAnimations.enabled = false
            OverflowAnimations.reload()
        }

        return Command.SINGLE_SUCCESS
    }
}
