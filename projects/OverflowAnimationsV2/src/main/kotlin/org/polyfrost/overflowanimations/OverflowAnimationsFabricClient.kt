

package org.polyfrost.overflowanimations

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin
import net.fabricmc.fabric.api.client.model.loading.v1.SimpleUnbakedExtraModel
import net.fabricmc.fabric.api.resource.v1.ResourceLoader
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.client.Minecraft
import org.polyfrost.overflowanimations.handler.OverflowAnimationsKeybinds
import org.polyfrost.overflowanimations.handler.command.OverflowAnimationsCommand
import org.polyfrost.overflowanimations.handler.networking.OverflowAnimationsNetworking
import org.polyfrost.overflowanimations.handler.rendering.updateOverlayTint

class OverflowAnimationsFabricClient : ClientModInitializer {
    override fun onInitializeClient() {
        OverflowAnimations.initialize()

        val modContainer = FabricLoader.getInstance().getModContainer(OverflowAnimationsConstants.MOD_ID)
            .orElseThrow({ RuntimeException("Mod container data could not be found for OverflowAnimations!") })
        for (pack in listOf("classic_textures", "classic_panorama", "classic_water")) {
            ResourceLoader.registerBuiltinPack(OverflowAnimations.location(pack), modContainer, PackActivationType.NORMAL)
        }

        ModelLoadingPlugin.register { context ->
            context.addModel(
                OverflowAnimationsConstants.FAST_GRASS_MODEL_KEY,
                SimpleUnbakedExtraModel.blockStateModel(OverflowAnimationsConstants.FAST_GRASS_MODEL_LOCATION)
            )
        }

        ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ -> dispatcher.register(OverflowAnimationsCommand.create()) }

        OverflowAnimationsKeybinds.bootstrap()
        OverflowAnimationsNetworking.bootstrap()

        Minecraft.getInstance().execute {
            updateOverlayTint() // Force update overlay for damageTintStyle
        }
    }
}
