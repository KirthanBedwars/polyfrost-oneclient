

package me.lucko.spark.common.util;

/**
 * Utility class for time-related operations.
 *
 * <p>Provides a monotonic timestamp that is immune to system clock adjustments,
 * making it suitable for measuring elapsed time and avoiding issues with backwards
 * time jumps caused by NTP synchronization or manual clock changes.</p>
 */
public enum TimeUtil {
    ;

    private static final long REFERENCE_NANOS = System.nanoTime();
    private static final long REFERENCE_MILLIS = System.currentTimeMillis();

    /**
     * Returns the current time in milliseconds based on a monotonic clock.
     *
     * <p>This method provides a timestamp that increases monotonically and is not
     * affected by system clock adjustments. It combines {@link System#currentTimeMillis()}
     * for wall-clock time with {@link System#nanoTime()} for monotonic progression.</p>
     *
     * <p>The returned value represents wall-clock time (similar to
     * {@code System.currentTimeMillis()}), but is guaranteed to always move forward
     * at a steady rate, even if the system clock is adjusted backwards.</p>
     *
     * @return the current time in milliseconds, based on a monotonic clock
     */
    public static long monotonicCurrentTimeMillis() {
        return REFERENCE_MILLIS + ((System.nanoTime() - REFERENCE_NANOS) / 1_000_000L);
    }
}
