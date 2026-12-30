

package me.lucko.spark.common.sampler.java;

import me.lucko.spark.common.sampler.ThreadGrouper;
import me.lucko.spark.common.sampler.aggregator.DataAggregator;
import me.lucko.spark.common.sampler.node.ThreadNode;
import me.lucko.spark.common.sampler.window.WindowStatisticsCollector;
import me.lucko.spark.common.tick.TickHook;
import me.lucko.spark.proto.SparkSamplerProtos.SamplerMetadata;

import java.lang.management.ThreadInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Implementation of {@link DataAggregator} which supports only including sampling data from "ticks"
 * which exceed a certain threshold in duration.
 */
public class TickedJavaDataAggregator extends JavaDataAggregator {

    /** Used to monitor the current "tick" of the server */
    private final TickHook tickHook;

    /** Tick durations under this threshold will not be inserted, measured in microseconds */
    private final long tickLengthThreshold;

    /** The expected number of samples in each tick */
    private final int expectedSize;

    /** Counts the number of ticks aggregated */
    private WindowStatisticsCollector.ExplicitTickCounter tickCounter;

    // state
    private int currentTick = -1;
    private TickList currentData = null;

    // guards currentData
    private final Object mutex = new Object();

    public TickedJavaDataAggregator(ExecutorService workerPool, ThreadGrouper threadGrouper, int interval, boolean ignoreSleeping, TickHook tickHook, int tickLengthThreshold) {
        super(workerPool, threadGrouper, interval, ignoreSleeping);
        this.tickHook = tickHook;
        this.tickLengthThreshold = TimeUnit.MILLISECONDS.toMicros(tickLengthThreshold);
        // 50 millis in a tick, plus 10 so we have a bit of room to go over
        double intervalMilliseconds = interval / 1000d;
        this.expectedSize = (int) ((50 / intervalMilliseconds) + 10);
    }

    public void setTickCounter(WindowStatisticsCollector.ExplicitTickCounter tickCounter) {
        this.tickCounter = tickCounter;
    }

    @Override
    public SamplerMetadata.DataAggregator getMetadata() {
        // push the current tick (so numberOfTicks is accurate)
        synchronized (this.mutex) {
            pushCurrentTick(Runnable::run);
            this.currentData = null;
        }

        return SamplerMetadata.DataAggregator.newBuilder()
                .setType(SamplerMetadata.DataAggregator.Type.TICKED)
                .setThreadGrouper(this.threadGrouper.asProto())
                .setTickLengthThreshold(this.tickLengthThreshold)
                .setNumberOfIncludedTicks(this.tickCounter.getTotalCountedTicks())
                .build();
    }

    @Override
    public void insertData(ThreadInfo threadInfo, int window) {
        synchronized (this.mutex) {
            int tick = this.tickHook.getCurrentTick();
            if (this.currentTick != tick || this.currentData == null) {
                pushCurrentTick(this.workerPool);
                this.currentTick = tick;
                this.currentData = new TickList(this.expectedSize, window);
            }

            this.currentData.addData(threadInfo);
        }
    }

    // guarded by 'mutex'
    private void pushCurrentTick(Executor executor) {
        TickList currentData = this.currentData;
        if (currentData == null) {
            return;
        }

        // approximate how long the tick lasted
        int tickLengthMicros = currentData.sizeWithoutTrailingSleeping() * this.interval;

        // don't push data below the threshold
        if (tickLengthMicros < this.tickLengthThreshold) {
            return;
        }

        executor.execute(currentData);
        this.tickCounter.increment();
    }

    @Override
    public List<ThreadNode> exportData() {
        // push the current tick
        synchronized (this.mutex) {
            pushCurrentTick(Runnable::run);
        }

        return super.exportData();
    }

    private final class TickList implements Runnable {
        private final List<ThreadInfo> list;
        private final int window;

        TickList(int expectedSize, int window) {
            this.list = new ArrayList<>(expectedSize);
            this.window = window;
        }

        @Override
        public void run() {
            for (ThreadInfo data : this.list) {
                writeData(data, this.window);
            }
        }

        public List<ThreadInfo> getList() {
            return this.list;
        }

        public int sizeWithoutTrailingSleeping() {
            // find the last index at which the thread wasn't sleeping
            for (int i = this.list.size() - 1; i >= 0; i--) {
                if (!isSleeping(this.list.get(i))) {
                    return i + 1; // add one to go from index to size
                }
            }
            return 0;
        }

        public void addData(ThreadInfo data) {
            this.list.add(data);
        }
    }
}
