

package me.lucko.spark.api.statistic;

import org.jspecify.annotations.NonNull;

/**
 * A statistic for which a rolling average in various windows is recorded.
 *
 * @param <W> the window type
 */
public interface Statistic<W extends Enum<W> & StatisticWindow> {

    /**
     * Gets the statistic name.
     *
     * @return the statistic name
     */
    @NonNull String name();

    /**
     * Gets the windows used for rolling averages.
     *
     * @return the windows
     */
    @NonNull W[] getWindows();

}
