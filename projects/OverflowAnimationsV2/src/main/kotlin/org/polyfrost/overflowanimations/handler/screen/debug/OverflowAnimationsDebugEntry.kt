

package org.polyfrost.overflowanimations.handler.screen.debug

import net.minecraft.client.gui.components.debug.DebugEntryCategory
//? if >=26.4
import net.minecraft.client.gui.components.debug.DebugGroup
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer
import net.minecraft.client.gui.components.debug.DebugScreenEntry
import net.minecraft.network.chat.Component
import net.minecraft.world.level.Level
import net.minecraft.world.level.chunk.LevelChunk
//? if <26.4
//import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.OverflowAnimationsConstants
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures

class OverflowAnimationsDebugEntry : DebugScreenEntry {
    companion object {
        val CATEGORY = DebugEntryCategory(Component.translatable("overflowanimations.category.debug"), Float.MAX_VALUE)

        //? if <26.4 {
        /*val GROUP = OverflowAnimations.location("debug")
        *///?} else
        val GROUP: DebugGroup = DebugGroup.Builder.titleless().build()
    }

    override fun display(
        displayer: DebugScreenDisplayer,
        serverOrClientLevel: Level?,
        clientChunk: LevelChunk?,
        serverChunk: LevelChunk?
    ) {
        val list = arrayListOf<String>()
        list.add("OverflowAnimations " + OverflowAnimationsConstants.VERSION + (if (OverflowAnimationsConstants.IS_DEVELOPMENT) " - Development Version" else ""))
        if (!ServerFeatureManager.ENABLED_SERVER_FEATURES.isEmpty()) {
            list.add("Enabled Server Features:")
            for (feature in ServerFeatures.allFeatures()) {
                if (feature != ServerFeatures.ALL) {
                    list.add(" - " + feature.identifier.path)
                }
            }
        }

        displayer.addToGroup(GROUP, list)
    }

    override fun isAllowed(reducedDebugInfo: Boolean) = true

    override fun category() = CATEGORY
}
