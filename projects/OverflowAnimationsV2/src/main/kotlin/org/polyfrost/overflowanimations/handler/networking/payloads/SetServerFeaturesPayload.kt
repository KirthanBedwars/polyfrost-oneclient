

package org.polyfrost.overflowanimations.handler.networking.payloads

import net.minecraft.network.FriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import org.polyfrost.overflowanimations.OverflowAnimations.animatiumLocation
import org.polyfrost.overflowanimations.OverflowAnimations.location
import org.polyfrost.overflowanimations.handler.server_features.ServerFeature
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures
import java.util.BitSet

data class SetServerFeaturesPayload(
    val features: Set<ServerFeature>,
    val payloadType: CustomPacketPayload.Type<SetServerFeaturesPayload>
) : CustomPacketPayload {
    companion object {
        val TYPES = listOf(
            CustomPacketPayload.Type<SetServerFeaturesPayload>(location("set_server_features")),
            CustomPacketPayload.Type(animatiumLocation("set_server_features"))
        )

        val FEATURE_SET_CODEC = object : StreamCodec<FriendlyByteBuf, Set<ServerFeature>> {
            override fun encode(
                buffer: FriendlyByteBuf,
                features: Set<ServerFeature>
            ) {
                val bitSet = BitSet()
                for (feature in features) {
                    bitSet.set(feature.raw)
                }

                buffer.writeBitSet(bitSet)
            }

            override fun decode(buffer: FriendlyByteBuf): Set<ServerFeature> {
                val bytes = ByteArray(buffer.readableBytes())
                buffer.readBytes(bytes)

                val bitSet = BitSet.valueOf(bytes)
                val features = hashSetOf<ServerFeature>()
                for (index in 0..<ServerFeatures.totalFeatures()) {
                    if (bitSet.get(index)) {
                        val feature = ServerFeatures.byRawId(index) ?: continue
                        if (feature == ServerFeatures.ALL) {
                            features.addAll(ServerFeatures.allFeatures())
                            break
                        }

                        features.add(feature)
                    }
                }

                return features
            }
        }

        fun streamCodec(type: CustomPacketPayload.Type<SetServerFeaturesPayload>) = StreamCodec.composite(
            FEATURE_SET_CODEC,
            SetServerFeaturesPayload::features
        ) { features -> SetServerFeaturesPayload(features, type) }
    }

    override fun type() = payloadType
}
