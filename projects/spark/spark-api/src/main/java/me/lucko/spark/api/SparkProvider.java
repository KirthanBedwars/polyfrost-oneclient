

package me.lucko.spark.api;

import org.jspecify.annotations.NonNull;

/**
 * Singleton provider for {@link Spark}.
 */
public final class SparkProvider {

    private static Spark instance;

    /**
     * Gets the singleton spark API instance.
     *
     * @return the spark API instance
     */
    public static @NonNull Spark get() {
        Spark instance = SparkProvider.instance;
        if (instance == null) {
            throw new IllegalStateException("spark has not loaded yet!");
        }
        return instance;
    }

    static void set(Spark impl) {
        SparkProvider.instance = impl;
    }

    private SparkProvider() {
        throw new AssertionError();
    }

}
