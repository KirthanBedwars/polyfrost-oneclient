

package me.lucko.spark.common.monitor.ping;

import com.google.common.collect.ImmutableMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PingStatisticsTest {

    @Test
    public void testEmpty() {
        PingStatistics stats = new PingStatistics(ImmutableMap::of, null);

        PingSummary summary = stats.currentSummary();
        assertEquals(0, summary.total());
        assertNull(stats.query("player"));
    }

    @Test
    public void testSimple() {
        PingStatistics stats = new PingStatistics(() -> ImmutableMap.of("Player1", 100, "Player2", 200, "Player3", 300), null);

        PingSummary summary = stats.currentSummary();
        assertEquals(600, summary.total());

        for (PingStatistics.PlayerPing playerPing : new PingStatistics.PlayerPing[]{
                stats.query("Player1"),
                stats.query("player1") // case insensitive
        }) {
            assertNotNull(playerPing);
            assertEquals(100, playerPing.ping());
            assertEquals("Player1", playerPing.name());
        }
    }

}
