

package org.polyfrost.overflowanimations.handler.networking.payloads

import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import org.polyfrost.overflowanimations.OverflowAnimations.animatiumLocation
import org.polyfrost.overflowanimations.OverflowAnimations.location
import org.polyfrost.overflowanimations.util.version.Version
import java.util.Optional

data class InfoPayload(
    val version: Version,
    val developmentVersion: Optional<String>,
    val payloadType: CustomPacketPayload.Type<InfoPayload> = TYPE
) : CustomPacketPayload {
    companion object {
        val TYPE = CustomPacketPayload.Type<InfoPayload>(location("info"))
        val TYPES = listOf(TYPE, CustomPacketPayload.Type(animatiumLocation("info")))

        fun streamCodec(type: CustomPacketPayload.Type<InfoPayload>) = StreamCodec.composite(
            Version.STREAM_CODEC,
            InfoPayload::version,
            ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8),
            InfoPayload::developmentVersion
        ) { version, developmentVersion -> InfoPayload(version, developmentVersion, type) }
    }

    override fun type() = payloadType
}
