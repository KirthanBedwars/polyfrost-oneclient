

package me.lucko.spark.common.util;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ThreadFinderTest {

    @Test
    public void testFindThread() {
        Thread thread = new Thread(() -> {
            try {
                Thread.sleep(100_000);
            } catch (InterruptedException e) {
                // ignore
            }
        }, "test-thread-1");
        thread.start();

        ThreadFinder threadFinder = new ThreadFinder();
        List<Thread> threads = threadFinder.getThreads().collect(Collectors.toList());
        assertTrue(threads.contains(thread));

        thread.interrupt();
    }

}
