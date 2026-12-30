

package me.lucko.spark.common.sampler;

import me.lucko.spark.proto.SparkSamplerProtos.SamplerMetadata;

import java.util.function.LongToDoubleFunction;

public enum SamplerMode {

    EXECUTION(
            value -> {
                // convert the duration from microseconds -> milliseconds
                return value / 1000d;
            },
            4, // ms
            SamplerMetadata.SamplerMode.EXECUTION
    ),

    ALLOCATION(
            value -> {
                // do nothing
                return value;
            },
            524287, // 512 KiB
            SamplerMetadata.SamplerMode.ALLOCATION
    ),

    LOCK(
            value -> {
                // convert the duration from nanoseconds -> milliseconds
                return value / 1000000d;
            },
            0.01, // ms (10 microseconds)
            SamplerMetadata.SamplerMode.LOCK
    );

    private final LongToDoubleFunction valueTransformer;
    private final double defaultInterval;
    private final SamplerMetadata.SamplerMode proto;

    SamplerMode(LongToDoubleFunction valueTransformer, double defaultInterval, SamplerMetadata.SamplerMode proto) {
        this.valueTransformer = valueTransformer;
        this.defaultInterval = defaultInterval;
        this.proto = proto;
    }

    public LongToDoubleFunction valueTransformer() {
        return this.valueTransformer;
    }

    public double defaultInterval() {
        return this.defaultInterval;
    }

    /**
     * Gets the metadata enum instance for this sampler mode.
     *
     * @return proto metadata
     */
    public SamplerMetadata.SamplerMode asProto() {
        return this.proto;
    }

}
