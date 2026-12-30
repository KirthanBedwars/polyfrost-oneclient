

package me.lucko.spark.sponge;

import me.lucko.spark.common.tick.AbstractTickHook;
import me.lucko.spark.common.tick.TickHook;
import org.spongepowered.api.Game;
import org.spongepowered.api.scheduler.ScheduledTask;
import org.spongepowered.api.scheduler.Task;
import org.spongepowered.api.util.Ticks;
import org.spongepowered.plugin.PluginContainer;

public class SpongeTickHook extends AbstractTickHook implements TickHook, Runnable {
    private final PluginContainer plugin;
    private final Game game;
    private ScheduledTask task;

    public SpongeTickHook(PluginContainer plugin, Game game) {
        this.plugin = plugin;
        this.game = game;
    }

    @Override
    public void run() {
        onTick();
    }

    @Override
    public void start() {
        Task task = Task.builder()
                .interval(Ticks.of(1))
                .plugin(this.plugin)
                .execute(this)
                .build();
        this.task = this.game.server().scheduler().submit(task);
    }

    @Override
    public void close() {
        this.task.cancel();
    }

}
