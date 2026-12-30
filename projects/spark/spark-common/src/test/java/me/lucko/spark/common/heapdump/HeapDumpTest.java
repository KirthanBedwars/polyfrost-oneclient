

package me.lucko.spark.common.heapdump;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class HeapDumpTest {

    @Test
    public void testHeapDump(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("heapdump.hprof");
        HeapDump.dumpHeap(file, false);
        assertTrue(Files.exists(file));
        Files.delete(file);
    }

}
