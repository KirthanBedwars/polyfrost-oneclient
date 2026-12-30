

package me.lucko.spark.common.monitor.cpu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CpuInfoTest {

    @Test
    public void testCpuInfo() {
        String model = CpuInfo.queryCpuModel();
        assertNotNull(model);
        //assertFalse(model.isEmpty());
        System.out.println(model);
    }

}
