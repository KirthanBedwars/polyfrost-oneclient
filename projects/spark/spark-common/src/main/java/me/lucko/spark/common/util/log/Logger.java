

package me.lucko.spark.common.util.log;

import java.util.logging.Level;

public interface Logger {

    /**
     * Print to the plugin logger.
     *
     * @param level the log level
     * @param msg the message
     */
    void log(Level level, String msg);

    /**
     * Print to the plugin logger.
     *
     * @param level the log level
     * @param msg the message
     * @param throwable the throwable
     */
    void log(Level level, String msg, Throwable throwable);

    /**
     * A fallback logger
     */
    Logger FALLBACK = new Logger() {
        @Override
        public void log(Level level, String msg) {
            if (level.intValue() >= 1000) {
                System.err.println(msg);
            } else {
                System.out.println(msg);
            }
        }

        @Override
        public void log(Level level, String msg, Throwable throwable) {
            if (isSevere(level)) {
                System.err.println(msg);
                if (throwable != null) {
                    throwable.printStackTrace(System.err);
                }
            } else {
                System.out.println(msg);
                if (throwable != null) {
                    throwable.printStackTrace(System.out);
                }
            }
        }
    };

    static boolean isSevere(Level level) {
        return level.intValue() >= 1000;
    }

    static boolean isWarning(Level level) {
        return level.intValue() >= 900;
    }
}
