

package me.lucko.spark.common.monitor.ping;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PingSummaryTest {

    @Test
    public void testSimple() {
        PingSummary summary = new PingSummary(new int[]{7, 3, 10, 5, 1, 4});
        assertEquals(5d, summary.mean());
        assertEquals(10d, summary.max());
        assertEquals(1d, summary.min());
        assertEquals(5d, summary.median());
        assertEquals(10d, summary.percentile95th());
        assertEquals(30, summary.total());
    }

}
