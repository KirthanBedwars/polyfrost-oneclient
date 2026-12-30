

package me.lucko.spark.bungeecord;

import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.SparkPlugin;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import me.lucko.spark.common.platform.PlatformInfo;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.common.sampler.source.SourceMetadata;
import net.kyori.adventure.platform.bungeecord.BungeeAudiences;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.TabExecutor;

import java.nio.file.Path;
import java.util.Collection;
import java.util.logging.Level;
import java.util.stream.Stream;

public class BungeeCordSparkPlugin extends Plugin implements SparkPlugin {
    private BungeeAudiences audienceFactory;
    private SparkPlatform platform;

    @Override
    public void onEnable() {
        this.audienceFactory = BungeeAudiences.create(this);
        this.platform = new SparkPlatform(this);
        this.platform.enable();
        getProxy().getPluginManager().registerCommand(this, new SparkCommand(this));
    }

    @Override
    public void onDisable() {
        this.platform.disable();
    }

    @Override
    public String getVersion() {
        return getDescription().getVersion();
    }

    @Override
    public Path getPluginDirectory() {
        return getDataFolder().toPath();
    }

    @Override
    public String getCommandName() {
        return "sparkb";
    }

    @Override
    public Stream<BungeeCordCommandSender> getCommandSenders() {
        return Stream.concat(
                getProxy().getPlayers().stream(),
                Stream.of(getProxy().getConsole())
        ).map(sender -> new BungeeCordCommandSender(sender, this.audienceFactory));
    }

    @Override
    public void executeAsync(Runnable task) {
        getProxy().getScheduler().runAsync(BungeeCordSparkPlugin.this, task);
    }

    @Override
    public void log(Level level, String msg) {
        getLogger().log(level, msg);
    }

    @Override
    public void log(Level level, String msg, Throwable throwable) {
        getLogger().log(level, msg, throwable);
    }

    @Override
    public ClassSourceLookup createClassSourceLookup() {
        return new BungeeCordClassSourceLookup();
    }

    @Override
    public Collection<SourceMetadata> getKnownSources() {
        return SourceMetadata.gather(
                getProxy().getPluginManager().getPlugins(),
                plugin -> plugin.getDescription().getName(),
                plugin -> plugin.getDescription().getVersion(),
                plugin -> plugin.getDescription().getAuthor(),
                plugin -> plugin.getDescription().getDescription()
        );
    }

    @Override
    public PlayerPingProvider createPlayerPingProvider() {
        return new BungeeCordPlayerPingProvider(getProxy());
    }

    @Override
    public PlatformInfo getPlatformInfo() {
        return new BungeeCordPlatformInfo(getProxy());
    }

    private static final class SparkCommand extends Command implements TabExecutor {
        private final BungeeCordSparkPlugin plugin;

        SparkCommand(BungeeCordSparkPlugin plugin) {
            super("sparkb", null, "sparkbungee");
            this.plugin = plugin;
        }

        @Override
        public void execute(CommandSender sender, String[] args) {
            this.plugin.platform.executeCommand(new BungeeCordCommandSender(sender, this.plugin.audienceFactory), args);
        }

        @Override
        public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
            return this.plugin.platform.tabCompleteCommand(new BungeeCordCommandSender(sender, this.plugin.audienceFactory), args);
        }

        @Override
        public boolean hasPermission(CommandSender sender) {
            return this.plugin.platform.hasPermissionForAnyCommand(new BungeeCordCommandSender(sender, this.plugin.audienceFactory));
        }
    }
}
