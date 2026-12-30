

package org.polyfrost.overflowanimations.handler.command.subcommands

import com.mojang.brigadier.Command
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import org.polyfrost.overflowanimations.handler.screen.PresetsScreen

class PresetsSubCommand : Command<FabricClientCommandSource> {
    companion object {
        @JvmField
        val UNIT = PresetsSubCommand()
    }

    override fun run(context: CommandContext<FabricClientCommandSource>): Int {
        val minecraft = context.getSource().client
        //? if <26.2 {
        /*minecraft.schedule({ minecraft.setScreen(PresetsScreen(minecraft.screen)) })
        *///?} else {
        minecraft.schedule({ minecraft.gui.setScreen(PresetsScreen(minecraft.gui.screen())) })
        //?}
        return Command.SINGLE_SUCCESS
    }
}
