

package me.lucko.spark.common.util;

import org.jspecify.annotations.NonNull;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/**
 * A {@link ScheduledThreadPoolExecutor} which logs uncaught exceptions.
 */
public class SparkScheduledThreadPoolExecutor extends ScheduledThreadPoolExecutor {
    public SparkScheduledThreadPoolExecutor(int corePoolSize) {
        super(corePoolSize, new SparkThreadFactory());
    }

    public SparkScheduledThreadPoolExecutor(int corePoolSize, @NonNull ThreadFactory threadFactory) {
        super(corePoolSize, threadFactory);
    }

    @Override
    protected void afterExecute(Runnable r, Throwable t) {
        super.afterExecute(r, t);
        if (t == null && r instanceof Future<?> && ((Future<?>) r).isDone()) {
            try {
                ((Future<?>) r).get();
            } catch (CancellationException ce) {
                t = ce;
            } catch (ExecutionException ee) {
                t = ee.getCause();
            } catch (InterruptedException ie) {
                // ignore/reset
                Thread.currentThread().interrupt();
            }
        }
        if (t != null) {
            SparkThreadFactory.EXCEPTION_HANDLER.uncaughtException(Thread.currentThread(), t);
        }
    }
}
