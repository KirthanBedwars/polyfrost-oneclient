

package org.polyfrost.overflowanimations.handler.command.subcommands

import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import org.polyfrost.overflowanimations.OverflowAnimations

class OnSubCommand : Command<FabricClientCommandSource> {
    companion object {
        @JvmField
        val UNIT = OnSubCommand()
    }

    override fun run(context: CommandContext<FabricClientCommandSource>): Int {
        val source = context.getSource()
        if (OverflowAnimations.isEnabled()) {
            source.sendFeedback(Component.literal("Mod is already enabled!").withStyle(ChatFormatting.YELLOW))
        } else {
            source.sendFeedback(Component.literal("Mod enabled.").withStyle(ChatFormatting.GREEN))
            OverflowAnimations.enabled = true
            OverflowAnimations.reload()
        }

        return Command.SINGLE_SUCCESS
    }
}
