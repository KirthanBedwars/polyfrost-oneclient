

package org.polyfrost.overflowanimations

//? if >1.8.9 {
import com.mojang.logging.LogUtils
//?}
//? if >1.8.9 <26.4
//import net.minecraft.SharedConstants
import net.minecraft.client.Minecraft
//? if >=26.4
import net.minecraft.client.core.registries.BuiltInClientRegistries
//? if >=1.21.9 <26.4
//import net.minecraft.client.gui.components.debug.DebugScreenEntries
//? if >=26.4
import net.minecraft.core.Registry
//? if >1.8.9
import net.minecraft.resources.Identifier
//? if >=26.4
import net.minecraft.util.DevUtil
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
//? if >=1.21.6
import org.polyfrost.overflowanimations.handler.rendering.lighting.LegacyDiffuseLighting
//? if >=1.21.9
import org.polyfrost.overflowanimations.handler.screen.debug.OverflowAnimationsDebugEntry
import org.polyfrost.overflowanimations.util.config.GeneralConfigUtil
//? if >1.8.9
import org.polyfrost.overflowanimations.util.reinitializeInventorySlots

object OverflowAnimations {
    //? if >1.8.9
    private val LOGGER = LogUtils.getLogger()

    @JvmStatic
    var enabled = true
        set(value) {
            field = value
            GeneralConfigUtil.put(GeneralConfigUtil.ENABLED_KEY, value)
        }

    @JvmStatic
    fun isEnabled(): Boolean = enabled

    @JvmStatic
    fun reloadIfInWorld() {
        if (Minecraft.getInstance().level != null) reload()
    }

    @JvmStatic
    fun reload() {
        val minecraft = Minecraft.getInstance()
        //? if <26.2 {
        /*minecraft.levelRenderer.allChanged()
        *///?} else {
        minecraft.levelExtractor.allChanged()
        //?}
        //? if >=1.21.6
        LegacyDiffuseLighting.refresh()
        //? if >1.8.9
        reinitializeInventorySlots()
    }

    //? if >1.8.9 {
    @JvmStatic
    fun location(path: String) = Identifier.fromNamespaceAndPath(OverflowAnimationsConstants.MOD_ID, path)

    // Network channels of Animatium, which this mod is based on, so servers built for it keep working
    fun animatiumLocation(path: String) = Identifier.fromNamespaceAndPath("animatium", path)

    @JvmStatic
    fun initialize() {
        if (OverflowAnimationsConstants.IS_DEVELOPMENT) {
            //~ if >=26.4 'SharedConstants' -> 'DevUtil'
            DevUtil.IS_RUNNING_IN_IDE = true
        }

        try {
            GeneralConfigUtil.load()
            enabled = GeneralConfigUtil.getBoolean(GeneralConfigUtil.ENABLED_KEY)
            LOGGER.info("Successfully loaded the overflowanimations utility config!")
        } catch (_: Exception) {
            LOGGER.error("Failed to load overflowanimations utility config, defaulting...")
        }
        OverflowAnimationsConfig.load()

        //? if <26.4 {
        /*DebugScreenEntries.register(OverflowAnimationsDebugEntry.GROUP, OverflowAnimationsDebugEntry())
        *///?} else
        Registry.register(BuiltInClientRegistries.DEBUG_SCREEN_ENTRY, location("debug"), OverflowAnimationsDebugEntry())
    }
    //?} else {
    /*@JvmStatic
    fun initialize() {
        OverflowAnimationsConfig.load()
        try {
            GeneralConfigUtil.load()
            enabled = GeneralConfigUtil.getBoolean(GeneralConfigUtil.ENABLED_KEY)
        } catch (_: Exception) {
        }
    }
    *///?}
}
