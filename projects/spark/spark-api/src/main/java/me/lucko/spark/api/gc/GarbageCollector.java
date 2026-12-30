

package me.lucko.spark.api.gc;

import org.jspecify.annotations.NonNull;

/**
 * Statistics about a garbage collector.
 *
 * <p>All time durations are measured in milliseconds.</p>
 */
public interface GarbageCollector {

    /**
     * Gets the name of the garbage collector.
     *
     * @return the name
     */
    @NonNull String name();

    /**
     * Gets the total number of collections performed.
     *
     * @return the total number of collections
     */
    long totalCollections();

    /**
     * Gets the total amount of time spent performing collections.
     *
     * <p>Measured in milliseconds.</p>
     *
     * @return the total time spent collecting
     */
    long totalTime();

    /**
     * Gets the average amount of time spent performing each collection.
     *
     * <p>Measured in milliseconds.</p>
     *
     * @return the average collection time
     */
    double avgTime();

    /**
     * Gets the average frequency at which collections are performed.
     *
     * <p>Measured in milliseconds.</p>
     *
     * @return the average frequency of collections
     */
    long avgFrequency();

}
