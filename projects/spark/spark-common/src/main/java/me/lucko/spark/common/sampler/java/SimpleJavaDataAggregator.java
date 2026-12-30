

package me.lucko.spark.common.sampler.java;

import me.lucko.spark.common.sampler.ThreadGrouper;
import me.lucko.spark.common.sampler.aggregator.DataAggregator;
import me.lucko.spark.proto.SparkSamplerProtos.SamplerMetadata;

import java.lang.management.ThreadInfo;
import java.util.concurrent.ExecutorService;

/**
 * Basic implementation of {@link DataAggregator}.
 */
public class SimpleJavaDataAggregator extends JavaDataAggregator {
    public SimpleJavaDataAggregator(ExecutorService workerPool, ThreadGrouper threadGrouper, int interval, boolean ignoreSleeping) {
        super(workerPool, threadGrouper, interval, ignoreSleeping);
    }

    @Override
    public SamplerMetadata.DataAggregator getMetadata() {
        return SamplerMetadata.DataAggregator.newBuilder()
                .setType(SamplerMetadata.DataAggregator.Type.SIMPLE)
                .setThreadGrouper(this.threadGrouper.asProto())
                .build();
    }

    @Override
    public void insertData(ThreadInfo threadInfo, int window) {
        writeData(threadInfo, window);
    }

}
