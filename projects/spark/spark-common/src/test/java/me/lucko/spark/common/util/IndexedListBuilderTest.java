

package me.lucko.spark.common.util;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IndexedListBuilderTest {

    @Test
    public void testIndexes() {
        IndexedListBuilder<String> builder = new IndexedListBuilder<>();

        assertEquals(0, builder.add("a"));
        assertEquals(1, builder.add("b"));
        assertEquals(2, builder.add("c"));

        assertEquals(Arrays.asList("a", "b", "c"), builder.build());
    }

}
