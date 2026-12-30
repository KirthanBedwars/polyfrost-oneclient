

package me.lucko.spark.common.monitor.memory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SystemMemoryInfoTest {

    @Test
    public void testMemoryInfo() {
        assertTrue(SystemMemoryInfo.getUsedPhysicalMemory() > 0);
        assertTrue(SystemMemoryInfo.getTotalPhysicalMemory() > 0);
        assertTrue(SystemMemoryInfo.getAvailablePhysicalMemory() > 0);
    }

}
