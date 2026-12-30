

package me.lucko.spark.api.statistic;

import org.jspecify.annotations.NonNull;

import java.time.Duration;

/**
 * A window in which a statistic is recorded as a rolling average.
 */
public interface StatisticWindow {

    /**
     * Gets the length of the window as a {@link Duration}.
     *
     * @return the length of the window
     */
    @NonNull Duration length();

    /**
     * The {@link StatisticWindow} used for CPU usage.
     */
    enum CpuUsage implements StatisticWindow {

        SECONDS_10(Duration.ofSeconds(10)),
        MINUTES_1(Duration.ofMinutes(1)),
        MINUTES_15(Duration.ofMinutes(15));

        private final Duration value;

        CpuUsage(Duration value) {
            this.value = value;
        }

        @Override
        public @NonNull Duration length() {
            return this.value;
        }
    }

    /**
     * The {@link StatisticWindow} used for TPS.
     */
    enum TicksPerSecond implements StatisticWindow {

        SECONDS_5(Duration.ofSeconds(5)),
        SECONDS_10(Duration.ofSeconds(10)),
        MINUTES_1(Duration.ofMinutes(1)),
        MINUTES_5(Duration.ofMinutes(5)),
        MINUTES_15(Duration.ofMinutes(15));

        private final Duration value;

        TicksPerSecond(Duration value) {
            this.value = value;
        }

        @Override
        public @NonNull Duration length() {
            return this.value;
        }
    }

    /**
     * The {@link StatisticWindow} used for MSPT.
     */
    enum MillisPerTick implements StatisticWindow {

        SECONDS_10(Duration.ofSeconds(10)),
        MINUTES_1(Duration.ofMinutes(1)),
        MINUTES_5(Duration.ofMinutes(5));

        private final Duration value;

        MillisPerTick(Duration value) {
            this.value = value;
        }

        @Override
        public @NonNull Duration length() {
            return this.value;
        }
    }

    /**
     * The {@link StatisticWindow} used for memory allocation.
     */
    enum MemoryAllocation implements StatisticWindow {

        MINUTES_1(Duration.ofMinutes(1)),
        MINUTES_5(Duration.ofMinutes(5)),
        MINUTES_15(Duration.ofMinutes(15));

        private final Duration value;

        MemoryAllocation(Duration value) {
            this.value = value;
        }

        @Override
        public @NonNull Duration length() {
            return this.value;
        }
    }

    /**
     * The {@link StatisticWindow} used for player ping.
     */
    enum PlayerPing implements StatisticWindow {
        MINUTES_15(Duration.ofMinutes(15));

        private final Duration value;

        PlayerPing(Duration value) {
            this.value = value;
        }

        @Override
        public @NonNull Duration length() {
            return this.value;
        }
    }

}
