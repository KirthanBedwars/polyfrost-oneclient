

package me.lucko.spark.minecraft;

import com.google.common.collect.ImmutableMap;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.Map;

public class MinecraftPlayerPingProvider implements PlayerPingProvider {
    private final MinecraftServer server;

    public MinecraftPlayerPingProvider(MinecraftServer server) {
        this.server = server;
    }

    @Override
    public Map<String, Integer> poll() {
        ImmutableMap.Builder<String, Integer> builder = ImmutableMap.builder();
        for (ServerPlayer player : this.server.getPlayerList().getPlayers()) {
            builder.put(player.getGameProfile().name(), player.connection.latency());
        }
        return builder.build();
    }
}
