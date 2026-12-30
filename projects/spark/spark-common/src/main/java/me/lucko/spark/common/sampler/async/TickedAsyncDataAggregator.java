

package me.lucko.spark.common.sampler.async;

import me.lucko.spark.common.sampler.ThreadGrouper;
import me.lucko.spark.common.tick.TickReporter;
import me.lucko.spark.proto.SparkSamplerProtos;

import java.util.concurrent.TimeUnit;

public class TickedAsyncDataAggregator extends AsyncDataAggregator {

    /** The callback called when this aggregator is closed, to clean up resources */
    private final Runnable closeCallback;

    /** Tick durations under this threshold will not be inserted, measured in milliseconds */
    private final long tickLengthThreshold;

    private final ExceedingTicksFilter filter;

    protected TickedAsyncDataAggregator(ThreadGrouper threadGrouper, boolean ignoreSleeping, TickReporter tickReporter, int tickLengthThreshold) {
        super(threadGrouper, ignoreSleeping);
        this.tickLengthThreshold = TimeUnit.MILLISECONDS.toMicros(tickLengthThreshold);
        this.filter = new ExceedingTicksFilter(tickLengthThreshold);
        tickReporter.addCallback(this.filter);
        this.closeCallback = () -> tickReporter.removeCallback(this.filter);
    }

    @Override
    public void insertData(ProfileSegment element, int window) {
        // with async-profiler clock=monotonic, the event time uses the same clock
        // as System.nanoTime(), so we can compare it directly
        long time = element.getTime();
        if (!this.filter.duringExceedingTick(time)) {
            return;
        }
        super.insertData(element, window);
    }

    @Override
    public SparkSamplerProtos.SamplerMetadata.DataAggregator getMetadata() {
        return SparkSamplerProtos.SamplerMetadata.DataAggregator.newBuilder()
                .setType(SparkSamplerProtos.SamplerMetadata.DataAggregator.Type.TICKED)
                .setThreadGrouper(this.threadGrouper.asProto())
                .setTickLengthThreshold(this.tickLengthThreshold)
                .setNumberOfIncludedTicks(this.filter.exceedingTicksCount())
                .build();

    }

    @Override
    public void close() {
        this.closeCallback.run();
    }

}
