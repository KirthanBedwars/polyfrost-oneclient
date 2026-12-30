

package me.lucko.spark.common.monitor.disk;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DiskUsageTest {

    @Test
    public void testDiskUsage() {
        assertTrue(DiskUsage.getUsed() > 0);
        assertTrue(DiskUsage.getTotal() > 0);
    }

}
