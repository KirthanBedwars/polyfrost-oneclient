package org.polyfrost.example.command

import cc.polyfrost.oneconfig.utils.commands.annotations.*
import org.polyfrost.example.ExampleMod
import org.polyfrost.example.config.ModConfig

@Command(value = ExampleMod.MODID, description = "Access the ${ExampleMod.NAME} GUI.")
class ExampleCommand {
    @Main
    private fun handle() {
        ModConfig.openGui()
    }
}