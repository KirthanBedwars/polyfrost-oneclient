

package me.lucko.spark.api;

import me.lucko.spark.api.gc.GarbageCollector;
import me.lucko.spark.api.placeholder.PlaceholderResolver;
import me.lucko.spark.api.statistic.misc.DoubleAverageInfo;
import me.lucko.spark.api.statistic.types.DoubleStatistic;
import me.lucko.spark.api.statistic.types.GenericStatistic;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Map;

import static me.lucko.spark.api.statistic.StatisticWindow.CpuUsage;
import static me.lucko.spark.api.statistic.StatisticWindow.MemoryAllocation;
import static me.lucko.spark.api.statistic.StatisticWindow.MillisPerTick;
import static me.lucko.spark.api.statistic.StatisticWindow.PlayerPing;
import static me.lucko.spark.api.statistic.StatisticWindow.TicksPerSecond;

/**
 * The spark API.
 */
public interface Spark {

    /**
     * Gets the CPU usage statistic for the current process (value between 0.0 and 1.0).
     *
     * @return the CPU process statistic
     */
    @NonNull DoubleStatistic<CpuUsage> cpuProcess();

    /**
     * Gets the CPU usage statistic for the overall system (value between 0.0 and 1.0).
     *
     * @return the CPU system statistic
     */
    @NonNull DoubleStatistic<CpuUsage> cpuSystem();

    /**
     * Gets the ticks per second statistic.
     *
     * <p>Returns {@code null} if the statistic is not supported.</p>
     *
     * @return the ticks per second statistic
     */
    @Nullable DoubleStatistic<TicksPerSecond> tps();

    /**
     * Gets the milliseconds per tick statistic.
     *
     * <p>Returns {@code null} if the statistic is not supported.</p>
     *
     * @return the milliseconds per tick statistic
     */
    @Nullable GenericStatistic<DoubleAverageInfo, MillisPerTick> mspt();

    /**
     * Gets the memory allocation statistic (bytes per second).
     *
     * <p>Returns {@code null} if the statistic is not supported.</p>
     *
     * @return the memory allocation statistic
     */
    @Nullable GenericStatistic<DoubleAverageInfo, MemoryAllocation> memoryAllocation();

    /**
     * Gets the player ping statistic (milliseconds).
     *
     * <p>Returns {@code null} if the statistic is not supported.</p>
     *
     * @return the player ping statistic
     */
    @Nullable GenericStatistic<DoubleAverageInfo, PlayerPing> playerPing();

    /**
     * Gets the garbage collector statistics.
     *
     * @return the garbage collector statistics
     */
    @NonNull Map<String, GarbageCollector> gc();

    /**
     * Gets a placeholder resolver.
     *
     * @return a placeholder resolver
     */
    @NonNull
    PlaceholderResolver placeholders();

}
