package me.lucko.spark.forge;

import com.google.common.collect.ImmutableMap;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;

import java.util.Map;

public class Forge189PlayerPingProvider implements PlayerPingProvider {
    private final MinecraftServer server;

    public Forge189PlayerPingProvider(MinecraftServer server) {
        this.server = server;
    }

    @Override
    public Map<String, Integer> poll() {
        ImmutableMap.Builder<String, Integer> builder = ImmutableMap.builder();
        for (EntityPlayerMP player : this.server.getConfigurationManager().playerEntityList) {
            builder.put(player.getGameProfile().getName(), player.ping);
        }
        return builder.build();
    }
}
