

package me.lucko.spark.common.monitor.memory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MemoryAllocationInfoTest {

    @Test
    public void testMemoryAllocationInfo() {
        long bytes = MemoryAllocationInfo.getTotalThreadAllocatedBytes();
        assertTrue(bytes >= 0);
    }
}
