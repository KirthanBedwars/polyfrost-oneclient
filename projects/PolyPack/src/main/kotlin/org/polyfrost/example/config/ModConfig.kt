package org.polyfrost.example.config

import cc.polyfrost.oneconfig.config.Config
import cc.polyfrost.oneconfig.config.annotations.*
import cc.polyfrost.oneconfig.config.data.*
import org.polyfrost.example.ExampleMod

object ModConfig : Config(Mod(ExampleMod.NAME, ModType.UTIL_QOL), "${ExampleMod.MODID}.json") {

    init {
        initialize()
    }
}