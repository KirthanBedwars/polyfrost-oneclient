

package me.lucko.spark.velocity;

import com.google.common.collect.ImmutableMap;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;

import java.util.Map;

public class VelocityPlayerPingProvider implements PlayerPingProvider {
    private final ProxyServer proxy;

    public VelocityPlayerPingProvider(ProxyServer proxy) {
        this.proxy = proxy;
    }

    @Override
    public Map<String, Integer> poll() {
        ImmutableMap.Builder<String, Integer> builder = ImmutableMap.builder();
        for (Player player : this.proxy.getAllPlayers()) {
            builder.put(player.getUsername(), (int) player.getPing());
        }
        return builder.build();
    }
}
