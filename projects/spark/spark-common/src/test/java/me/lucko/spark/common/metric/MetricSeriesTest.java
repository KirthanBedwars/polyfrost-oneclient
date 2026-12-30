

package me.lucko.spark.common.metric;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MetricSeriesTest {

    @Test
    public void testEmpty() {
        MetricSeries<Double> series = new MetricSeries<>(Duration.ofMillis(10), 1);
        assertTrue(series.isEmpty());
        assertEquals(0, series.size());
        assertEquals(0, series.newestTimestamp());
        assertEquals(0, series.oldestTimestamp());
        series.forEach((timestamp, value) -> {
            throw new AssertionError("Should not be called");
        });

        MetricSeries.Export export = series.export();
        assertEquals(0, export.startTimestampMs());
        assertEquals(0, export.timestampDeltasMs().length);
        assertEquals(0, export.values().length);
    }

    @Test
    public void testAppend() {
        MetricSeries<Double> series = new MetricSeries<>(Duration.ofMillis(10), 1);
        series.record(1, 1.0);
        series.record(2, 2.0);

        assertEquals(2, series.size());
        assertFalse(series.isEmpty());
        assertEquals(2, series.newestTimestamp());
        assertEquals(1, series.oldestTimestamp());

        series.forEach((timestamp, value) -> {
            if (timestamp == 1) {
                assertEquals(1.0, value);
            } else if (timestamp == 2) {
                assertEquals(2.0, value);
            } else {
                throw new AssertionError("Unexpected timestamp: " + timestamp);
            }
        });

        MetricSeries.Export export = series.export();
        assertEquals(1, export.startTimestampMs());
        assertArrayEquals(new int[]{0, 1}, export.timestampDeltasMs());
        assertArrayEquals(new Object[]{1.0, 2.0}, export.values());
    }

    @Test
    public void testRetention() {
        MetricSeries<Double> series = new MetricSeries<>(Duration.ofMillis(10), 1);
        series.record(10, 1.0);
        series.record(20, 2.0);
        series.record(30, 3.0);

        assertEquals(30, series.newestTimestamp());
        assertEquals(20, series.oldestTimestamp());
        assertEquals(2, series.size());

        MetricSeries.Export export = series.export();
        assertEquals(20, export.startTimestampMs());
        assertArrayEquals(new int[]{0, 10}, export.timestampDeltasMs());
        assertArrayEquals(new Object[]{2.0, 3.0}, export.values());
    }

}
