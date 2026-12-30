

package me.lucko.spark.common.ws;

import me.lucko.bytesocks.client.BytesocksClient;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.util.SparkScheduledThreadPoolExecutor;
import me.lucko.spark.common.util.SparkThreadFactory;
import me.lucko.spark.proto.SparkProtos;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/**
 * Represents a 'health report' connection with the spark viewer.
 */
public class HealthReportViewerSocket extends ViewerSocket {

    private final ScheduledExecutorService scheduler = new SparkScheduledThreadPoolExecutor(1, new SparkThreadFactory("spark-heath-report-socket-worker", false));

    public HealthReportViewerSocket(SparkPlatform platform, BytesocksClient client) throws Exception {
        super(platform, client);
        this.scheduler.scheduleAtFixedRate(this::tryTick, 10, 10, TimeUnit.SECONDS);
    }

    public void tryTick() {
        try {
            tick();
        } catch (Exception e) {
            this.platform.getPlugin().log(Level.WARNING, "Error whilst sending updated statistics to the socket", e);
        }
    }

    public void tick() {
        if (checkShouldClose()) {
            return;
        }

        SparkProtos.PlatformStatistics platform = this.platform.getStatisticsProvider().getPlatformStatistics(this.platform.getStartupGcStatistics(), false);
        SparkProtos.SystemStatistics system = this.platform.getStatisticsProvider().getSystemStatistics();
        SparkProtos.Metrics metrics = this.platform.getMetrics().exportProto();

        sendUpdatedStatistics(platform, system, metrics);
    }

    @Override
    public void close() {
        this.scheduler.shutdownNow();
        super.close();
    }
}
