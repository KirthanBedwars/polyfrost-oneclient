

package me.lucko.spark.minecraft.sender;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.entity.Entity;

import java.util.UUID;

public abstract class MinecraftServerCommandSender extends MinecraftCommandSender {
    public MinecraftServerCommandSender(CommandSourceStack source) {
        super(source);
    }

    @Override
    public String getName() {
        String name = this.delegate.getTextName();
        if (this.delegate.getEntity() != null && name.equals("Server")) {
            return "Console";
        }
        return name;
    }

    @Override
    public UUID getUniqueId() {
        Entity entity = this.delegate.getEntity();
        return entity != null ? entity.getUUID() : null;
    }

    @Override
    protected Object getObjectForComparison() {
        UUID uniqueId = getUniqueId();
        if (uniqueId != null) {
            return uniqueId;
        }
        Entity entity = this.delegate.getEntity();
        if (entity != null) {
            return entity;
        }
        return getName();
    }
}
