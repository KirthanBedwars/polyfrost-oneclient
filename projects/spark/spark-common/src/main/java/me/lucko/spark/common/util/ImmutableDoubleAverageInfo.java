

package me.lucko.spark.common.util;

import me.lucko.spark.api.statistic.misc.DoubleAverageInfo;

public class ImmutableDoubleAverageInfo implements DoubleAverageInfo {
    private final double mean;
    private final double max;
    private final double min;
    private final double median;
    private final double percentile95th;

    public ImmutableDoubleAverageInfo(double mean, double max, double min, double median, double percentile95th) {
        this.mean = mean;
        this.max = max;
        this.min = min;
        this.median = median;
        this.percentile95th = percentile95th;
    }
    
    public ImmutableDoubleAverageInfo(DoubleAverageInfo other) {
        this.mean = other.mean();
        this.max = other.max();
        this.min = other.min();
        this.median = other.median();
        this.percentile95th = other.percentile95th();
    }

    @Override
    public double mean() {
        return this.mean;
    }

    @Override
    public double max() {
        return this.max;
    }

    @Override
    public double min() {
        return this.min;
    }

    @Override
    public double median() {
        return this.median;
    }

    @Override
    public double percentile95th() {
        return this.percentile95th;
    }

    @Override
    public double percentile(double percentile) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String toString() {
        return "ImmutableDoubleAverageInfo{" +
                "mean=" + this.mean +
                ", max=" + this.max +
                ", min=" + this.min +
                ", median=" + this.median +
                ", percentile95th=" + this.percentile95th +
                '}';
    }
}
