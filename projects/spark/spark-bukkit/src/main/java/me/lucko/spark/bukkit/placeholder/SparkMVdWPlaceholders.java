

package me.lucko.spark.bukkit.placeholder;

import be.maximvdw.placeholderapi.PlaceholderAPI;
import be.maximvdw.placeholderapi.PlaceholderReplaceEvent;
import be.maximvdw.placeholderapi.PlaceholderReplacer;
import me.lucko.spark.bukkit.BukkitSparkPlugin;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.util.SparkPlaceholder;

public class SparkMVdWPlaceholders implements PlaceholderReplacer {
    private final SparkPlatform platform;

    public SparkMVdWPlaceholders(BukkitSparkPlugin plugin, SparkPlatform platform) {
        this.platform = platform;
        PlaceholderAPI.registerPlaceholder(plugin, "spark_*", this);
    }

    @Override
    public String onPlaceholderReplace(PlaceholderReplaceEvent event) {
        String placeholder = event.getPlaceholder();
        if (!placeholder.startsWith("spark_")) {
            return null;
        }

        String identifier = placeholder.substring("spark_".length());
        return SparkPlaceholder.resolveFormattingCode(this.platform, identifier);
    }
}
