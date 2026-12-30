

package me.lucko.spark.common.sampler.java;

import me.lucko.spark.common.sampler.node.StackTraceNode;
import me.lucko.spark.common.sampler.node.exporter.AbstractNodeExporter;
import me.lucko.spark.common.sampler.window.ProtoTimeEncoder;
import me.lucko.spark.common.util.MethodDisambiguator;
import me.lucko.spark.proto.SparkSamplerProtos;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.List;

/**
 * Node exporter for the {@link JavaSampler}.
 */
public class JavaNodeExporter extends AbstractNodeExporter {
    private final MergeStrategy mergeStrategy;
    private final MethodDisambiguator methodDisambiguator;

    public JavaNodeExporter(ProtoTimeEncoder timeEncoder, MergeStrategy mergeStrategy, MethodDisambiguator methodDisambiguator) {
        super(timeEncoder);
        this.mergeStrategy = mergeStrategy;
        this.methodDisambiguator = methodDisambiguator;
    }

    protected SparkSamplerProtos.StackTraceNode export(StackTraceNode stackTraceNode, Iterable<Integer> childrenRefs) {
        SparkSamplerProtos.StackTraceNode.Builder proto = SparkSamplerProtos.StackTraceNode.newBuilder()
                .setClassName(stackTraceNode.getClassName())
                .setMethodName(stackTraceNode.getMethodName());

        double[] times = stackTraceNode.encodeTimesForProto(this.timeEncoder);
        for (double time : times) {
            proto.addTimes(time);
        }

        int lineNumber = stackTraceNode.getLineNumber();
        if (lineNumber >= 0) {
            proto.setLineNumber(lineNumber);
        }

        if (this.mergeStrategy.separateParentCalls()) {
            int parentLineNumber = stackTraceNode.getParentLineNumber();
            if (parentLineNumber >= 0) {
                proto.setParentLineNumber(parentLineNumber);
            }
        }

        this.methodDisambiguator.disambiguate(stackTraceNode)
                .map(MethodDisambiguator.MethodDescription::getDescription)
                .ifPresent(proto::setMethodDesc);

        proto.addAllChildrenRefs(childrenRefs);

        return proto.build();
    }

    @Override
    protected Collection<StackTraceNode> exportChildren(Collection<StackTraceNode> children) {
        if (children.isEmpty()) {
            return children;
        }

        List<StackTraceNode> list = new ArrayList<>(children.size());
        BitSet detached = new BitSet();

        outer:
        for (StackTraceNode child : children) {
            for (int i = 0; i < list.size(); i++) {
                StackTraceNode other = list.get(i);
                if (this.mergeStrategy.shouldMerge(this.methodDisambiguator, other, child)) {
                    if (!detached.get(i)) {
                        other = other.copy();
                        list.set(i, other);
                        detached.set(i);
                    }
                    other.merge(child);
                    continue outer;
                }
            }
            list.add(child);
        }
        return list;
    }
}
