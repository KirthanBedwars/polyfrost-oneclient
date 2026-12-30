

package me.lucko.spark.common.tick;

import com.google.common.collect.ImmutableList;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TickReporterTest {

    @Test
    public void testAbstractReporter() {
        AbstractTickReporter reporter = new AbstractTickReporter() {
            @Override
            public void start() {

            }

            @Override
            public void close() {

            }
        };

        List<Double> durations = new ArrayList<>();
        TickReporter.Callback callback = durations::add;

        reporter.addCallback(callback);

        reporter.onTick(1.0);
        assertEquals(ImmutableList.of(1.0), durations);

        reporter.onTick(2.0);
        assertEquals(ImmutableList.of(1.0, 2.0), durations);

        reporter.removeCallback(callback);

        reporter.onTick(3.0);
        assertEquals(ImmutableList.of(1.0, 2.0), durations);
    }

    @Test
    public void testSimpleReporter() {
        SimpleTickReporter reporter = new SimpleTickReporter() {
            @Override
            public void start() {

            }
        };

        List<Double> durations = new ArrayList<>();
        TickReporter.Callback callback = durations::add;

        reporter.addCallback(callback);

        reporter.onStart();
        assertEquals(0, durations.size());

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            // ignore
        }

        reporter.onEnd();

        assertEquals(1, durations.size());
        assertTrue(durations.get(0) > 0);
    }

}
