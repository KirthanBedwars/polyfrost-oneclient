

package me.lucko.spark.common.platform.world;

import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CountMapTest {

    @Test
    public void testSimple() {
        CountMap.Simple<String> countMap = new CountMap.Simple<>(new HashMap<>());
        assertTrue(countMap.asMap().isEmpty());

        countMap.increment("test");
        assertTrue(countMap.asMap().containsKey("test"));
        assertEquals(1, countMap.asMap().get("test").get());

        countMap.add("test", 5);
        assertEquals(6, countMap.asMap().get("test").get());

        countMap.increment("test2");

        assertEquals(7, countMap.total().get());
    }

}
