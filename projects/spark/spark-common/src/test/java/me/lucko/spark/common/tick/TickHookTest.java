

package me.lucko.spark.common.tick;

import com.google.common.collect.ImmutableList;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TickHookTest {

    @Test
    public void testAbstractHook() {
        AbstractTickHook hook = new AbstractTickHook() {
            @Override
            public void start() {

            }

            @Override
            public void close() {

            }
        };

        assertEquals(0, hook.getCurrentTick());

        List<Integer> ticks = new ArrayList<>();
        TickHook.Callback callback = ticks::add;

        hook.addCallback(callback);

        hook.onTick();
        assertEquals(1, hook.getCurrentTick());
        assertEquals(ImmutableList.of(0), ticks);

        hook.onTick();
        assertEquals(2, hook.getCurrentTick());
        assertEquals(ImmutableList.of(0, 1), ticks);

        hook.removeCallback(callback);

        hook.onTick();
        assertEquals(3, hook.getCurrentTick());
        assertEquals(ImmutableList.of(0, 1), ticks);
    }

}
