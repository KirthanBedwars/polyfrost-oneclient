

package me.lucko.spark.common.activitylog;

import me.lucko.spark.common.command.sender.CommandSender;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ActivityLogTest {

    private static final CommandSender.Data USER = new CommandSender.Data("Test", UUID.fromString("5937921d-7051-45e1-bac7-3bbfdc12444f"));

    @Test
    public void testSaveLoad(@TempDir Path tempDir) {
        long time = System.currentTimeMillis();

        ActivityLog log = new ActivityLog(tempDir.resolve("activity-log.json"));
        log.addToLog(Activity.fileActivity(USER, time, "Profiler", "path/to/profile.sparkprofile"));
        log.addToLog(Activity.urlActivity(USER, time, "Profiler", "https://spark.lucko.me/abcd"));
        log.save();

        ActivityLog log2 = new ActivityLog(tempDir.resolve("activity-log.json"));
        log2.load();

        // check the log contents
        assertEquals(
                log.getLog().stream().map(Activity::serialize).collect(Collectors.toList()),
                log2.getLog().stream().map(Activity::serialize).collect(Collectors.toList())
        );
    }

}
