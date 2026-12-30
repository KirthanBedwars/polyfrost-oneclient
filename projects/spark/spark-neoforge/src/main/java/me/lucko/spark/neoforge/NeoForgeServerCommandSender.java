

package me.lucko.spark.neoforge;

import me.lucko.spark.minecraft.sender.MinecraftServerCommandSender;
import me.lucko.spark.neoforge.plugin.NeoForgeServerSparkPlugin;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.server.permission.PermissionAPI;

public class NeoForgeServerCommandSender extends MinecraftServerCommandSender {
    private final NeoForgeServerSparkPlugin plugin;

    public NeoForgeServerCommandSender(CommandSourceStack commandSource, NeoForgeServerSparkPlugin plugin) {
        super(commandSource);
        this.plugin = plugin;
    }

    @Override
    public boolean hasPermission(String permission) {
        ServerPlayer player = this.delegate.getPlayer();
        if (player != null) {
            return PermissionAPI.getPermission(player, this.plugin.getPermissionNode(permission));
        } else {
            return true;
        }
    }
}
