

package org.polyfrost.overflowanimations.legacy.compat

import dev.rdh.argentum.impl.render.entity.instancing.EntityCapture
import dev.rdh.argentum.impl.render.gui.hud.item.GuiItemIcons
import net.fabricmc.loader.api.FabricLoader

object Argentum {
    private val LOADED = FabricLoader.getInstance().isModLoaded("argentum")

    fun capturingEntity(): Boolean = LOADED && EntityCapture.current() != null

    @JvmStatic
    fun bakingGuiItem(): Boolean = LOADED && GuiItemIcons.baking()
}
