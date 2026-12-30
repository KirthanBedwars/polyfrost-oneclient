

package me.lucko.spark.bukkit;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import me.lucko.spark.common.tick.AbstractTickReporter;
import me.lucko.spark.common.tick.TickReporter;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class PaperTickReporter extends AbstractTickReporter implements TickReporter, Listener {
    private final Plugin plugin;

    public PaperTickReporter(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onServerTickEvent(ServerTickEndEvent e) {
        onTick(e.getTickDuration());
    }

    @Override
    public void start() {
        this.plugin.getServer().getPluginManager().registerEvents(this, this.plugin);
    }

    @Override
    public void close() {
        HandlerList.unregisterAll(this);
    }

}
