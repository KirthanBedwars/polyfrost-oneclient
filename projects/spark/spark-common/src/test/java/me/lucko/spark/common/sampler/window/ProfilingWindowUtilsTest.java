

package me.lucko.spark.common.sampler.window;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.function.IntPredicate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProfilingWindowUtilsTest {

    @Test
    public void testTimeToWindow() {
        Instant baseTime = Instant.ofEpochMilli(28532770);
        int baseWindow = ProfilingWindowUtils.monotonicTimeToWindow(28532770);

        assertEquals(baseWindow + 1, ProfilingWindowUtils.monotonicTimeToWindow(baseTime.plusSeconds(60).toEpochMilli()));
        assertEquals(baseWindow + 2, ProfilingWindowUtils.monotonicTimeToWindow(baseTime.plusSeconds(120).toEpochMilli()));
        assertEquals(baseWindow - 1, ProfilingWindowUtils.monotonicTimeToWindow(baseTime.minusSeconds(60).toEpochMilli()));
        assertEquals(baseWindow - 2, ProfilingWindowUtils.monotonicTimeToWindow(baseTime.minusSeconds(120).toEpochMilli()));
    }

    @Test
    public void testKeepHistoryBefore() {
        IntPredicate predicate = ProfilingWindowUtils.keepHistoryBefore(100);
        assertFalse(predicate.test(99));
        assertFalse(predicate.test(100));
        assertFalse(predicate.test(101));

        assertFalse(predicate.test(40));
        assertTrue(predicate.test(39));
        assertTrue(predicate.test(0));
        assertTrue(predicate.test(-10));
    }

}
