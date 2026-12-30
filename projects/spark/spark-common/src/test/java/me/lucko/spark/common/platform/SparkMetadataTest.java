

package me.lucko.spark.common.platform;

import me.lucko.spark.test.plugin.TestCommandSender;
import me.lucko.spark.test.plugin.TestSparkPlugin;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SparkMetadataTest {

    @Test
    public void testGather(@TempDir Path directory) {
        try (TestSparkPlugin plugin = new TestSparkPlugin(directory)) {
            SparkMetadata metadata = SparkMetadata.gather(plugin.platform(), TestCommandSender.INSTANCE.toData(), Collections.emptyMap());
            assertNotNull(metadata);
        }
    }

}
