

package me.lucko.spark.common.monitor.memory;

import me.lucko.spark.common.metric.Metrics;
import me.lucko.spark.common.monitor.MonitoringExecutor;
import me.lucko.spark.common.util.TimeUtil;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;

/**
 * Monitors the /process memory usage.
 */
public enum MemoryMonitor {
    ;

    /** The MemoryMXBean instance */
    private static final MemoryMXBean BEAN = ManagementFactory.getMemoryMXBean();

    static {
        MonitoringExecutor.scheduleAtFixedRateMillis(new PollingTask(), Metrics.INTERVAL_MILLIS);
    }

    /**
     * Ensures that the static initializer has been called.
     */
    @SuppressWarnings("EmptyMethod")
    public static void ensureMonitoring() {
        // intentionally empty
    }

    /**
     * Task to poll memory usage.
     */
    private static final class PollingTask implements Runnable {

        @Override
        public void run() {
            long timeMillis = TimeUtil.monotonicCurrentTimeMillis();
            Metrics.MEMORY_USAGE_HEAP.record(timeMillis, BEAN.getHeapMemoryUsage());
            Metrics.MEMORY_USAGE_NON_HEAP.record(timeMillis, BEAN.getNonHeapMemoryUsage());
        }
    }

}
