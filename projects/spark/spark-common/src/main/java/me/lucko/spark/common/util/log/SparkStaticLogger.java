

package me.lucko.spark.common.util.log;

import java.util.logging.Level;

/**
 * Special logger for use by classes that don't easily have access to a
 * {@link me.lucko.spark.common.SparkPlatform} instance.
 *
 * <p>This avoids warnings on platforms like Paper that get upset if plugins use
 * {@link System#out} or {@link System#err}.</p>
 */
public enum SparkStaticLogger {
    ;

    private static Logger logger = Logger.FALLBACK;

    public synchronized static void setLogger(Logger logger) {
        if (SparkStaticLogger.logger == null) {
            SparkStaticLogger.logger = logger;
        }
    }

    public static void log(Level level, String msg, Throwable throwable) {
        logger.log(level, msg, throwable);
    }

    public static void log(Level level, String msg) {
        logger.log(level, msg);
    }

}
