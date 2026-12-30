

package me.lucko.spark.api.statistic.types;

import me.lucko.spark.api.statistic.Statistic;
import me.lucko.spark.api.statistic.StatisticWindow;
import org.jspecify.annotations.NonNull;

/**
 * A {@link Statistic} with a {@code double} value.
 *
 * @param <W> the window type
 */
public interface DoubleStatistic<W extends Enum<W> & StatisticWindow> extends Statistic<W> {

    /**
     * Polls the current value of the statistic in the given window.
     *
     * @param window the window
     * @return the value
     */
    double poll(@NonNull W window);

    /**
     * Polls the current values of the statistic in all windows.
     *
     * @return the values
     */
    double[] poll();

}
