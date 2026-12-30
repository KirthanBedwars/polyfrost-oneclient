

package me.lucko.spark.minecraft.sender;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.entity.Entity;

import java.util.UUID;

public class MinecraftClientCommandSender extends MinecraftCommandSender {
    public MinecraftClientCommandSender(CommandSourceStack source) {
        super(source);
    }

    @Override
    public String getName() {
        return this.delegate.getTextName();
    }

    @Override
    public UUID getUniqueId() {
        Entity entity = this.delegate.getEntity();
        if (entity instanceof LocalPlayer player) {
            return player.getUUID();
        }
        return null;
    }

    @Override
    public boolean hasPermission(String permission) {
        return true;
    }

    @Override
    protected Object getObjectForComparison() {
        return this.delegate.getEntity();
    }
}
