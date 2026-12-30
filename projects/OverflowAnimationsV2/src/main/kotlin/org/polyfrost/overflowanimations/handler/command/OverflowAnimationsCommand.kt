

package org.polyfrost.overflowanimations.handler.command

import com.mojang.brigadier.Command
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
//? if <26.1 {
/*import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager
*///?} else {
import net.fabricmc.fabric.api.client.command.v2.ClientCommands
//?}
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.handler.command.subcommands.BirthdaySubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.DebugSubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.OffSubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.OnSubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.PresetsSubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.ReloadSubCommand
import java.util.Calendar
import java.util.Random
import java.util.UUID

class OverflowAnimationsCommand : Command<FabricClientCommandSource> {
    companion object {
        val UUIDS = listOf(
            UUID.fromString("41ee11aa-bde8-40e2-8283-f51c23a9c817"), // lowercasebtw
            UUID.fromString("b0f27308-0a70-43bf-b025-45c12979b7ad"), // lowercasebtw
            UUID.fromString("0e3ee1e0-f4d2-4550-8fe9-4f7a0d2cd08a"), // Mixces
            UUID.fromString("a5331404-0e77-440e-8bef-24c071dac1ae"), // Wyvest
            UUID.fromString("d8f72541-823d-4ded-9f7f-b67fdb34f43c"), // Tellinq
            UUID.fromString("c8bcf862-e997-4a54-9c59-681bd22096e5"), // Couleur
            UUID.fromString("4a34d440-475d-4ae8-9fd8-56284c5678fd") // Term4
        )

        fun create(): LiteralArgumentBuilder<FabricClientCommandSource> {
            //? if <26.1 {
            /*val command = ClientCommandManager.literal("overflowanimations").executes(OverflowAnimationsCommand())
            *///?} else {
            val command = ClientCommands.literal("overflowanimations").executes(OverflowAnimationsCommand())
            //?}
            command.then(subCommand("on", OnSubCommand.UNIT))
            command.then(subCommand("off", OffSubCommand.UNIT))
            command.then(subCommand("reload", ReloadSubCommand.UNIT))
            command.then(subCommand("presets", PresetsSubCommand.UNIT))

            val calendar = Calendar.getInstance()
            if (calendar.get(Calendar.MONTH) == Calendar.SEPTEMBER && calendar.get(Calendar.DAY_OF_MONTH) == 6) {
                command.then(subCommand("birthday", BirthdaySubCommand.UNIT))
            }

            val uuid = Minecraft.getInstance().gameProfile.id()
            if (uuid in UUIDS) {
                command.then(subCommand("debug", DebugSubCommand.UNIT))
            }

            return command
        }

        private fun subCommand(name: String, command: Command<FabricClientCommandSource>) =
            LiteralArgumentBuilder.literal<FabricClientCommandSource>(name).executes(command)
    }

    override fun run(context: CommandContext<FabricClientCommandSource>): Int {
        val source = context.getSource()
        source.sendFeedback(Component.literal("Opening config menu...").withColor(Random().nextInt(0xFFFFFF)))

        source.client.schedule { OverflowAnimationsConfig.openScreen() }

        return Command.SINGLE_SUCCESS
    }
}
