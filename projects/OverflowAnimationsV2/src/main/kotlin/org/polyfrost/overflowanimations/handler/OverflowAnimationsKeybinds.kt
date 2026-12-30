

package org.polyfrost.overflowanimations.handler

import com.mojang.blaze3d.platform.InputConstants
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
//? if <26.1 {
/*import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
*///?} else {
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
//?}
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.OverflowAnimations.location
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import java.util.function.Consumer

object OverflowAnimationsKeybinds {
    private val REGISTRY = arrayListOf<Binding>()
    private val OVERFLOWANIMATIONS_CATEGORY = KeyMapping.Category(location("common"))

    val CONFIG_SCREEN = create(
        "Open Mod Configuration",
        InputConstants.KEY_BACKSLASH
    ) { OverflowAnimationsConfig.openScreen() }

    val RELOAD = create(
        "Reload Mod",
        InputConstants.KEY_END
    ) { _ -> OverflowAnimations.reload() }

    fun bootstrap() {
        ClientTickEvents.END_CLIENT_TICK.register { tick(it) }
        for (binding in REGISTRY) {
            //? if <26.1 {
            /*KeyBindingHelper.registerKeyBinding(binding.mapping)
            *///?} else {
            KeyMappingHelper.registerKeyMapping(binding.mapping)
            //?}
        }
    }

    private fun tick(minecraft: Minecraft) {
        for (binding in REGISTRY) {
            if (binding.mapping.consumeClick()) {
                minecraft.schedule {
                    binding.onClick.accept(minecraft)
                }
            }
        }
    }

    private fun create(
        name: String,
        keybind: Int,
        onClick: Consumer<Minecraft>
    ): KeyMapping {
        val mapping = KeyMapping(name, keybind, OVERFLOWANIMATIONS_CATEGORY)
        REGISTRY.add(Binding(mapping, onClick))
        return mapping
    }

    private data class Binding(val mapping: KeyMapping, val onClick: Consumer<Minecraft>)
}
