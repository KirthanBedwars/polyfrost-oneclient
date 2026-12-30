

package me.lucko.spark.common.sampler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.regex.Matcher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ThreadGrouperTest {

    @Test
    public void testByName() {
        ThreadGrouper threadGrouper = ThreadGrouper.BY_NAME.get();

        String group = threadGrouper.getGroup(1, "main");
        assertEquals("main", group);

        String label = threadGrouper.getLabel("main");
        assertEquals("main", label);
    }

    @Test
    public void testAsOne() {
        ThreadGrouper threadGrouper = ThreadGrouper.AS_ONE.get();

        String group = threadGrouper.getGroup(1, "main");
        assertEquals("root", group);

        String label = threadGrouper.getLabel("root");
        assertEquals("All (x1)", label);

        group = threadGrouper.getGroup(2, "main2");
        assertEquals("root", group);

        label = threadGrouper.getLabel("root");
        assertEquals("All (x2)", label);
    }

    @Test
    public void testByPool() {
        ThreadGrouper threadGrouper = ThreadGrouper.BY_POOL.get();

        String group = threadGrouper.getGroup(1, "main");
        assertEquals("main", group);

        String label = threadGrouper.getLabel("main");
        assertEquals("main", label);

        group = threadGrouper.getGroup(2, "Test Pool - #1");
        assertEquals("Test Pool", group);

        label = threadGrouper.getLabel("Test Pool");
        assertEquals("Test Pool (x1)", label);

        group = threadGrouper.getGroup(3, "Test Pool - #2");
        assertEquals("Test Pool", group);

        label = threadGrouper.getLabel("Test Pool");
        assertEquals("Test Pool (x2)", label);

        group = threadGrouper.getGroup(4, "Test Pool (3)");
        assertEquals("Test Pool", group);

        label = threadGrouper.getLabel("Test Pool");
        assertEquals("Test Pool (x3)", label);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Test Pool 1",
            "Test Pool - 2",
            "Test Pool - #3",
            "Test Pool (4)",
            "Test Pool - (5)",
            "Test Pool (#6)"
    })
    public void testByPoolRegex(String threadName) {
        Matcher matcher = ThreadGrouper.ByPool.PATTERN.matcher(threadName);
        assertTrue(matcher.matches());
        assertEquals("Test Pool", matcher.group(1));
    }

}
