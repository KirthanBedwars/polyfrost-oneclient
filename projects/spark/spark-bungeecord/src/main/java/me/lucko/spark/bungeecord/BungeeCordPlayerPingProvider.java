

package me.lucko.spark.bungeecord;

import com.google.common.collect.ImmutableMap;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;

import java.util.Map;

public class BungeeCordPlayerPingProvider implements PlayerPingProvider {
    private final ProxyServer proxy;

    public BungeeCordPlayerPingProvider(ProxyServer proxy) {
        this.proxy = proxy;
    }

    @Override
    public Map<String, Integer> poll() {
        ImmutableMap.Builder<String, Integer> builder = ImmutableMap.builder();
        for (ProxiedPlayer player : this.proxy.getPlayers()) {
            builder.put(player.getName(), player.getPing());
        }
        return builder.build();
    }
}
