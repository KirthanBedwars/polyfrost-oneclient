

package me.lucko.spark.common.monitor.ping;

import java.util.Map;

/**
 * Provides information about player ping RTT.
 */
@FunctionalInterface
public interface PlayerPingProvider {

    /**
     * Poll current player pings in milliseconds.
     *
     * <p>The map keys are player names and the values are the ping values.</p>
     *
     * @return a map of player pings
     */
    Map<String, Integer> poll();

}
