

package me.lucko.spark.common.sampler.window;

import com.google.common.collect.ImmutableMap;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.LongAdder;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProtoTimeEncoderTest {

    @Test
    public void testSimple() {
        ProtoTimeEncoder encoder = new ProtoTimeEncoder(l -> l, IntStream.of(7, 1, 3, 5));
        assertArrayEquals(new int[]{1, 3, 5, 7}, encoder.getKeys());

        assertArrayEquals(new double[]{0, 0, 0, 0}, encoder.encode(ImmutableMap.of()));
        assertArrayEquals(new double[]{0, 100, 0, 0}, encoder.encode(ImmutableMap.of(3, longAdder(100))));
        assertArrayEquals(new double[]{0, 100, 200, 0}, encoder.encode(ImmutableMap.of(3, longAdder(100), 5, longAdder(200))));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> encoder.encode(ImmutableMap.of(9, longAdder(300))));
        assertTrue(ex.getMessage().startsWith("No index for key 9"));
    }

    private static LongAdder longAdder(long l) {
        LongAdder longAdder = new LongAdder();
        longAdder.add(l);
        return longAdder;
    }

}
