

package me.lucko.spark.common.sampler.node.exporter;

import me.lucko.spark.common.sampler.node.ThreadNode;
import me.lucko.spark.proto.SparkSamplerProtos;

/**
 * Exports a {@link ThreadNode} to a protobuf message.
 */
public interface NodeExporter {

    /**
     * Exports a {@link ThreadNode} to a protobuf message.
     *
     * @param threadNode the thread node
     * @return the exported protobuf message
     */
    SparkSamplerProtos.ThreadNode export(ThreadNode threadNode);

}
