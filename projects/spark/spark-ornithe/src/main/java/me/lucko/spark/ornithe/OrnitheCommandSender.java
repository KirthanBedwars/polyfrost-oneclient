

package me.lucko.spark.ornithe;

import me.lucko.spark.common.command.sender.AbstractCommandSender;
import me.lucko.spark.ornithe.plugin.OrnitheSparkPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.source.CommandSource;
import net.minecraft.text.Text;

import java.util.UUID;

public class OrnitheCommandSender extends AbstractCommandSender<CommandSource> {
    private final OrnitheSparkPlugin plugin;

    public OrnitheCommandSender(CommandSource source, OrnitheSparkPlugin plugin) {
        super(source);
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        if (super.delegate instanceof PlayerEntity) {
            return ((PlayerEntity) super.delegate).getGameProfile().getName();
        } else if (super.delegate instanceof MinecraftServer) {
            return "Console";
        } else {
            return "unknown:" + super.delegate.getClass().getSimpleName();
        }
    }

    @Override
    public UUID getUniqueId() {
        if (super.delegate instanceof PlayerEntity) {
            return ((PlayerEntity) super.delegate).getUuid();
        }
        return null;
    }

    @Override
    public void sendMessage(Component message) {
        String json = GsonComponentSerializer.colorDownsamplingGson().serialize(message);
        this.plugin.executeSync(() -> super.delegate.sendMessage(Text.Serializer.fromJson(json)));
    }

    @Override
    public boolean hasPermission(String permission) {
        return this.plugin.hasPermission(super.delegate, permission);
    }
}
