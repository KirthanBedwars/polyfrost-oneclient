package dev.deftu.omnicore.internal.chat

import dev.deftu.omnicore.api.chat.Audience
import dev.deftu.omnicore.api.chat.OmniChat
import dev.deftu.omnicore.api.chat.TitleInfo
import dev.deftu.omnicore.api.sound.OmniServerSounds
import dev.deftu.omnicore.api.sound.OmniSound
import dev.deftu.textile.Text
import net.minecraft.server.MinecraftServer
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
public class ServerAudience(private val server: MinecraftServer) : Audience {
    override fun sendChat(text: Text) {
        OmniChat.broadcastChatMessage(server, text)
    }

    override fun sendActionBar(text: Text) {
        OmniChat.broadcastActionBar(server, text)
    }

    override fun sendTitle(titleInfo: TitleInfo) {
        OmniChat.broadcastTitle(server, titleInfo)
    }

    override fun playSound(sound: OmniSound, volume: Float, pitch: Float) {
        OmniServerSounds.play(server, sound, volume, pitch)
    }
}
