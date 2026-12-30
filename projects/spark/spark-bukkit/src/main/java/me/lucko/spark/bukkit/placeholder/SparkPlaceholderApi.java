

package me.lucko.spark.bukkit.placeholder;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.lucko.spark.bukkit.BukkitSparkPlugin;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.util.SparkPlaceholder;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class SparkPlaceholderApi extends PlaceholderExpansion {
    private final BukkitSparkPlugin plugin;
    private final SparkPlatform platform;

    public SparkPlaceholderApi(BukkitSparkPlugin plugin, SparkPlatform platform) {
        this.plugin = plugin;
        this.platform = platform;
        register();
    }

    @Override
    public String onPlaceholderRequest(Player p, String params) {
        return onRequest(null, params);
    }

    @Override
    public String onRequest(OfflinePlayer p, String params) {
        return SparkPlaceholder.resolveFormattingCode(this.platform, params);
    }

    @Override
    public String getIdentifier() {
        return "spark";
    }

    @Override
    public String getAuthor() {
        return String.join(", ", this.plugin.getDescription().getAuthors());
    }

    @Override
    public String getVersion() {
        return this.plugin.getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public boolean canRegister() {
        return true;
    }
}
