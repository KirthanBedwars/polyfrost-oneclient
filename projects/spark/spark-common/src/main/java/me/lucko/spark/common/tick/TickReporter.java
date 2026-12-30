

package me.lucko.spark.common.tick;

/**
 * A reporting callback for the game's "tick loop".
 */
public interface TickReporter extends AutoCloseable {

    /**
     * Starts the reporter
     */
    void start();

    /**
     * Stops the reporter
     */
    @Override
    void close();

    /**
     * Adds a callback to be called each time the tick increments
     *
     * @param runnable the callback
     */
    void addCallback(Callback runnable);

    /**
     * Removes a callback
     *
     * @param runnable callback
     */
    void removeCallback(Callback runnable);

    interface Callback {
        void onTick(double duration);
    }

}
