

package me.lucko.spark.common.platform;

import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.metric.Metrics;
import me.lucko.spark.common.monitor.MonitoringExecutor;
import me.lucko.spark.common.platform.world.AsyncWorldInfoProvider;
import me.lucko.spark.common.platform.world.WorldInfoProvider;

import java.util.concurrent.ScheduledFuture;

public class WorldMetricsCollector implements Runnable, AutoCloseable {
    private final AsyncWorldInfoProvider infoProvider;
    private final Metrics metrics;
    private ScheduledFuture<?> task;

    public WorldMetricsCollector(SparkPlatform platform) {
        WorldInfoProvider worldInfoProvider = platform.getPlugin().createWorldInfoProvider();
        this.infoProvider = worldInfoProvider == WorldInfoProvider.NO_OP ? null : new AsyncWorldInfoProvider(platform, worldInfoProvider);
        this.metrics = platform.getMetrics();
    }

    public void start() {
        if (this.infoProvider == null) {
            return;
        }
        this.task = MonitoringExecutor.scheduleAtFixedRateMillis(this, Metrics.INTERVAL_MILLIS);
    }

    @Override
    public void run() {
        WorldInfoProvider.CountsResult counts = this.infoProvider.getCounts();
        if (counts != null) {
            this.metrics.worldInfo().record(counts);
        }
    }

    @Override
    public void close() {
        if (this.task != null) {
            this.task.cancel(false);
        }
    }
}
