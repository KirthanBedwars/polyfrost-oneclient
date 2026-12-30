

package me.lucko.spark.fabric;

import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import me.lucko.spark.common.command.sender.AbstractCommandSender;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.ComponentSerialization;

import java.util.UUID;

public class FabricClientCommandSender extends AbstractCommandSender<FabricClientCommandSource> {
    public FabricClientCommandSender(FabricClientCommandSource commandSource) {
        super(commandSource);
    }

    public FabricClientCommandSender(ClientSuggestionProvider commandSource) {
        this((FabricClientCommandSource) commandSource);
    }

    @Override
    public String getName() {
        return this.delegate.getPlayer().getGameProfile().name();
    }

    @Override
    public UUID getUniqueId() {
        return this.delegate.getPlayer().getUUID();
    }

    @Override
    public void sendMessage(Component message) {
        net.minecraft.network.chat.Component component = ComponentSerialization.CODEC.decode(
                RegistryAccess.EMPTY.createSerializationContext(JsonOps.INSTANCE),
                GsonComponentSerializer.gson().serializeToTree(message)
        ).getOrThrow(JsonParseException::new).getFirst();
        this.delegate.sendFeedback(component);
    }

    @Override
    public boolean hasPermission(String permission) {
        return true;
    }

    @Override
    protected Object getObjectForComparison() {
        return this.delegate.getPlayer();
    }
}
