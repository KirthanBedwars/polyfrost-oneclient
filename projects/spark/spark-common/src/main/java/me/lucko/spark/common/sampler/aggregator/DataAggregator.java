

package me.lucko.spark.common.sampler.aggregator;

import me.lucko.spark.common.sampler.node.ThreadNode;
import me.lucko.spark.proto.SparkSamplerProtos.SamplerMetadata;

import java.util.List;
import java.util.function.IntPredicate;

/**
 * Aggregates sampling data.
 */
public interface DataAggregator {

    /**
     * Forms the output data
     *
     * @return the output data
     */
    List<ThreadNode> exportData();

    /**
     * Prunes windows of data from this aggregator if the given {@code timeWindowPredicate} returns true.
     *
     * @param timeWindowPredicate the predicate
     */
    void pruneData(IntPredicate timeWindowPredicate);

    /**
     * Gets metadata about the data aggregator instance.
     */
    SamplerMetadata.DataAggregator getMetadata();

}
