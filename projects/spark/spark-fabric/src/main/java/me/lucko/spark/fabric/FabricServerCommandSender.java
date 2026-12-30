

package me.lucko.spark.fabric;

import me.lucko.fabric.api.permissions.v0.Permissions;
import me.lucko.spark.minecraft.sender.MinecraftServerCommandSender;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;

public class FabricServerCommandSender extends MinecraftServerCommandSender {
    private static final Permission PERMISSION_LEVEL_OWNERS = new Permission.HasCommandLevel(PermissionLevel.OWNERS);

    public FabricServerCommandSender(CommandSourceStack commandSource) {
        super(commandSource);
    }

    @Override
    public boolean hasPermission(String permission) {
        return Permissions.getPermissionValue(this.delegate, permission).orElseGet(() -> {
            ServerPlayer player = this.delegate.getPlayer();
            MinecraftServer server = this.delegate.getServer();
            if (player != null) {
                if (server != null && server.isSingleplayerOwner(player.nameAndId())) {
                    return true;
                }
                return player.permissions().hasPermission(PERMISSION_LEVEL_OWNERS);
            }
            return true;
        });
    }
}
