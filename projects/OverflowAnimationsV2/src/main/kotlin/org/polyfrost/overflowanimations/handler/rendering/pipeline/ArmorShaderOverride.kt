

package org.polyfrost.overflowanimations.handler.rendering.pipeline

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.minecraft.resources.Identifier
import net.minecraft.server.packs.resources.ResourceManager
import net.minecraft.server.packs.resources.ResourceManagerReloadListener
import org.polyfrost.overflowanimations.handler.compatibility.IrisUtil

object ArmorShaderOverride : ResourceManagerReloadListener {
    private val ARMOR_SHADERS = listOf("shaders/core/entity.vsh", "shaders/core/entity.fsh").map(Identifier::withDefaultNamespace)

    private var overridden = false
    private var shaderPackInUse = false

    @JvmField
    var isDrawingGui = false

    init {
        ClientTickEvents.END_CLIENT_TICK.register { shaderPackInUse = IrisUtil.isShaderPackInUse() }
    }

    /**
     * Iris shader packs replace the entity shader and vertex format in the world, but not for entities drawn in a GUI.
     */
    @JvmStatic
    val isOverridden get() = overridden && (isDrawingGui || !shaderPackInUse)

    override fun onResourceManagerReload(resourceManager: ResourceManager) {
        overridden = ARMOR_SHADERS.any { shader ->
            resourceManager.getResource(shader).map { it.sourcePackId() != "vanilla" }.orElse(false)
        }
    }
}
