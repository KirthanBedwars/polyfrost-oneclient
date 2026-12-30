

package me.lucko.spark.common.sampler;

import me.lucko.spark.common.sampler.async.AsyncSampler;
import me.lucko.spark.common.sampler.java.JavaSampler;
import me.lucko.spark.proto.SparkSamplerProtos.SamplerMetadata;

public enum SamplerType {
    JAVA(JavaSampler.class, SamplerMetadata.SamplerEngine.JAVA),
    ASYNC(AsyncSampler.class, SamplerMetadata.SamplerEngine.ASYNC);

    private final Class<? extends Sampler> expectedClass;
    private final SamplerMetadata.SamplerEngine proto;

    SamplerType(Class<? extends Sampler> expectedClass, SamplerMetadata.SamplerEngine proto) {
        this.expectedClass = expectedClass;
        this.proto = proto;
    }

    public Class<? extends Sampler> implClass() {
        return this.expectedClass;
    }

    public SamplerMetadata.SamplerEngine asProto() {
        return this.proto;
    }

}
