

package me.lucko.spark.common.util;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RollingAverageTest {

    @Test
    public void testMean() {
        RollingAverage ra = new RollingAverage(3);
        ra.add(BigDecimal.valueOf(1));
        ra.add(BigDecimal.valueOf(2));
        ra.add(BigDecimal.valueOf(3));

        assertEquals(2, ra.mean());
        ra.add(BigDecimal.valueOf(4));
        assertEquals(3, ra.mean());
        ra.add(BigDecimal.valueOf(5));
        assertEquals(4, ra.mean());
        ra.add(BigDecimal.valueOf(6));
        assertEquals(5, ra.mean());
    }

    @Test
    public void testMax() {
        RollingAverage ra = new RollingAverage(3);
        ra.add(BigDecimal.valueOf(1));
        ra.add(BigDecimal.valueOf(2));
        ra.add(BigDecimal.valueOf(3));

        assertEquals(3, ra.max());
    }

    @Test
    public void testMin() {
        RollingAverage ra = new RollingAverage(3);
        ra.add(BigDecimal.valueOf(1));
        ra.add(BigDecimal.valueOf(2));
        ra.add(BigDecimal.valueOf(3));

        assertEquals(1, ra.min());
    }

    @Test
    public void testPercentile() {
        RollingAverage ra = new RollingAverage(3);
        ra.add(BigDecimal.valueOf(1));
        ra.add(BigDecimal.valueOf(2));
        ra.add(BigDecimal.valueOf(3));

        assertEquals(1, ra.percentile(0));
        assertEquals(2, ra.percentile(0.25));
        assertEquals(2, ra.percentile(0.5));
        assertEquals(3, ra.percentile(0.75));
        assertEquals(3, ra.percentile(1));
    }

    @Test
    public void testToImmutableList() {
        RollingAverage ra = new RollingAverage(3);
        ra.add(BigDecimal.valueOf(1));
        ra.add(BigDecimal.valueOf(2));
        ra.add(BigDecimal.valueOf(3));

        ImmutableDoubleAverageInfo immutable = ra.toImmutable();
        assertEquals(2, immutable.mean());

        // ra changes, but immutable does not
        ra.add(BigDecimal.valueOf(4));
        assertEquals(3, ra.mean());
        assertEquals(2, immutable.mean());
    }

}
