

package org.polyfrost.overflowanimations.handler.networking

import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationConnectionEvents
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationNetworking
import net.fabricmc.fabric.api.client.networking.v1.ClientLoginConnectionEvents
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking
import net.minecraft.client.Minecraft
import org.polyfrost.overflowanimations.OverflowAnimationsConstants
import org.polyfrost.overflowanimations.handler.networking.payloads.InfoPayload
import org.polyfrost.overflowanimations.handler.networking.payloads.SetServerFeaturesPayload
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatureManager

object OverflowAnimationsNetworking {
    private fun reset(client: Minecraft) = client.schedule { ServerFeatureManager.ENABLED_SERVER_FEATURES.clear() }

    fun bootstrap() {
        ClientLoginConnectionEvents.DISCONNECT.register { _, client -> reset(client) }
        ClientConfigurationConnectionEvents.DISCONNECT.register { _, client -> reset(client) }
        ClientPlayConnectionEvents.DISCONNECT.register { _, client -> reset(client) }
        ClientConfigurationConnectionEvents.INIT.register { _, client -> reset(client) }

        for (type in InfoPayload.TYPES) {
            //? if <26.1 {
            /*PayloadTypeRegistry.playC2S()
            *///?} else {
            PayloadTypeRegistry.serverboundPlay()
            //?}
                .register(type, InfoPayload.streamCodec(type))
            ServerPlayNetworking.registerGlobalReceiver(type) { _, _ -> /* NO-OP */ }
        }
        ClientPlayConnectionEvents.JOIN.register { _, sender, _ ->
            InfoPayload.TYPES.firstOrNull(ClientPlayNetworking::canSend)?.let { type ->
                sender.sendPacket(OverflowAnimationsConstants.INFO_PAYLOAD.copy(payloadType = type))
            }
        }

        for (type in SetServerFeaturesPayload.TYPES) {
            //? if <26.1 {
            /*PayloadTypeRegistry.configurationS2C()
            *///?} else {
            PayloadTypeRegistry.clientboundConfiguration()
            //?}
                .register(type, SetServerFeaturesPayload.streamCodec(type))
            ClientConfigurationNetworking.registerGlobalReceiver(type) { payload, context ->
                context.client().schedule {
                    ServerFeatureManager.ENABLED_SERVER_FEATURES.clear()
                    ServerFeatureManager.ENABLED_SERVER_FEATURES.addAll(payload.features)
                }
            }

            //? if <26.1 {
            /*PayloadTypeRegistry.playS2C()
            *///?} else {
            PayloadTypeRegistry.clientboundPlay()
            //?}
                .register(type, SetServerFeaturesPayload.streamCodec(type))
            ClientPlayNetworking.registerGlobalReceiver(type) { payload, context ->
                context.client().schedule {
                    ServerFeatureManager.ENABLED_SERVER_FEATURES.clear()
                    ServerFeatureManager.ENABLED_SERVER_FEATURES.addAll(payload.features)
                }
            }
        }
    }
}
