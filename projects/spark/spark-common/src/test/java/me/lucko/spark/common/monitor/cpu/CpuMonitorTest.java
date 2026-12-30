

package me.lucko.spark.common.monitor.cpu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CpuMonitorTest {

    @Test
    public void testCpuLoad() {
        assertTrue(CpuMonitor.processLoad() >= 0);
        assertTrue(CpuMonitor.systemLoad() >= 0);
    }

}
