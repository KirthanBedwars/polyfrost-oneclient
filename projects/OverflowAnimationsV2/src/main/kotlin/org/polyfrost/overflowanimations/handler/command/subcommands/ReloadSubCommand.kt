

package org.polyfrost.overflowanimations.handler.command.subcommands

import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import org.polyfrost.overflowanimations.OverflowAnimations

class ReloadSubCommand : Command<FabricClientCommandSource> {
    companion object {
        @JvmField
        val UNIT = ReloadSubCommand()
    }

    override fun run(context: CommandContext<FabricClientCommandSource>): Int {
        val source = context.getSource()
        source.sendFeedback(Component.literal("Mod reloaded.").withStyle(ChatFormatting.GREEN))
        OverflowAnimations.reload()
        return Command.SINGLE_SUCCESS
    }
}
