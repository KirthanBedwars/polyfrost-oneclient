

package me.lucko.spark.ornithe;

import com.google.common.collect.ImmutableMap;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.entity.living.player.ServerPlayerEntity;

import java.util.Map;

public class OrnithePlayerPingProvider implements PlayerPingProvider {
    private final MinecraftServer server;

    public OrnithePlayerPingProvider(MinecraftServer server) {
        this.server = server;
    }

    @Override
    public Map<String, Integer> poll() {
        ImmutableMap.Builder<String, Integer> builder = ImmutableMap.builder();
        for (ServerPlayerEntity player : this.server.getPlayerManager().getAll()) {
            builder.put(player.getGameProfile().getName(), player.ping);
        }
        return builder.build();
    }
}
