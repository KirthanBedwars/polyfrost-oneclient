

package me.lucko.spark.test.plugin;

import me.lucko.spark.common.command.sender.CommandSender;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.ansi.ANSIComponentSerializer;

import java.util.UUID;

public enum TestCommandSender implements CommandSender {
    INSTANCE;

    private final UUID uniqueId = new UUID(0, 0);

    @Override
    public String getName() {
        return "Test";
    }

    @Override
    public UUID getUniqueId() {
        return this.uniqueId;
    }

    @Override
    public void sendMessage(Component message) {
        System.out.println(ANSIComponentSerializer.ansi().serialize(message));
    }

    @Override
    public boolean hasPermission(String permission) {
        return true;
    }
}
