

package me.lucko.spark.forge;

import me.lucko.spark.forge.plugin.ForgeServerSparkPlugin;
import me.lucko.spark.minecraft.sender.MinecraftServerCommandSender;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.server.permission.PermissionAPI;

public class ForgeServerCommandSender extends MinecraftServerCommandSender {
    private final ForgeServerSparkPlugin plugin;

    public ForgeServerCommandSender(CommandSourceStack commandSource, ForgeServerSparkPlugin plugin) {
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
