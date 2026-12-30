

package me.lucko.spark.common.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TimeUtilTest {

    @Test
    public void testMonotonicCurrentTimeMillis() {
        long clockTimeMillis = System.currentTimeMillis();
        long monotonicTimeNow = TimeUtil.monotonicCurrentTimeMillis();

        // approximate check that the monotonic time is within 1 second of the system clock time
        assertEquals(clockTimeMillis, monotonicTimeNow, 1000L);
    }

}
