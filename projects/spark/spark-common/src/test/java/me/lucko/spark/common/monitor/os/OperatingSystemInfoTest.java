

package me.lucko.spark.common.monitor.os;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class OperatingSystemInfoTest {

    @Test
    public void testOperatingSystemInfo() {
        OperatingSystemInfo info = OperatingSystemInfo.poll();
        assertNotNull(info);
        assertNotNull(info.name());
        assertNotNull(info.version());
        assertNotNull(info.arch());

        System.out.println(info.name());
        System.out.println(info.version());
        System.out.println(info.arch());
    }

}
