

package me.lucko.spark.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import me.lucko.spark.common.SparkBuildInfo;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.SparkPlugin;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import me.lucko.spark.common.platform.PlatformInfo;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.common.sampler.source.SourceMetadata;
import org.slf4j.Logger;

import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.logging.Level;
import java.util.stream.Stream;

@Plugin(
        id = "spark",
        name = "spark",
        version = SparkBuildInfo.VERSION,
        description = SparkBuildInfo.DESCRIPTION,
        authors = {"Luck"}
)
public class VelocitySparkPlugin implements SparkPlugin, SimpleCommand {

    private final ProxyServer proxy;
    private final Logger logger;
    private final Path configDirectory;

    private SparkPlatform platform;

    @Inject
    public VelocitySparkPlugin(ProxyServer proxy, Logger logger, @DataDirectory Path configDirectory) {
        this.proxy = proxy;
        this.logger = logger;
        this.configDirectory = configDirectory;
    }

    @Subscribe(order = PostOrder.FIRST)
    public void onEnable(ProxyInitializeEvent e) {
        this.platform = new SparkPlatform(this);
        this.platform.enable();
        this.proxy.getCommandManager().register("sparkv", this, "sparkvelocity");
    }

    @Subscribe(order = PostOrder.LAST)
    public void onDisable(ProxyShutdownEvent e) {
        this.platform.disable();
    }

    @Override
    public void execute(Invocation inv) {
        this.platform.executeCommand(new VelocityCommandSender(inv.source()), inv.arguments());
    }

    @Override
    public List<String> suggest(Invocation inv) {
        return this.platform.tabCompleteCommand(new VelocityCommandSender(inv.source()), inv.arguments());
    }

    @Override
    public boolean hasPermission(Invocation inv) {
        return this.platform.hasPermissionForAnyCommand(new VelocityCommandSender(inv.source()));
    }

    @Override
    public String getVersion() {
        return VelocitySparkPlugin.class.getAnnotation(Plugin.class).version();
    }

    @Override
    public Path getPluginDirectory() {
        return this.configDirectory;
    }

    @Override
    public String getCommandName() {
        return "sparkv";
    }

    @Override
    public Stream<VelocityCommandSender> getCommandSenders() {
        return Stream.concat(
                this.proxy.getAllPlayers().stream(),
                Stream.of(this.proxy.getConsoleCommandSource())
        ).map(VelocityCommandSender::new);
    }

    @Override
    public void executeAsync(Runnable task) {
        this.proxy.getScheduler().buildTask(this, task).schedule();
    }

    @Override
    public void log(Level level, String msg) {
        if (level.intValue() >= 1000) { // severe
            this.logger.error(msg);
        } else if (level.intValue() >= 900) { // warning
            this.logger.warn(msg);
        } else {
            this.logger.info(msg);
        }
    }

    @Override
    public void log(Level level, String msg, Throwable throwable) {
        if (level.intValue() >= 1000) { // severe
            this.logger.error(msg, throwable);
        } else if (level.intValue() >= 900) { // warning
            this.logger.warn(msg, throwable);
        } else {
            this.logger.info(msg, throwable);
        }
    }

    @Override
    public ClassSourceLookup createClassSourceLookup() {
        return new VelocityClassSourceLookup(this.proxy.getPluginManager());
    }

    @Override
    public Collection<SourceMetadata> getKnownSources() {
        return SourceMetadata.gather(
                this.proxy.getPluginManager().getPlugins(),
                plugin -> plugin.getDescription().getId(),
                plugin -> plugin.getDescription().getVersion().orElse("unspecified"),
                plugin -> String.join(", ", plugin.getDescription().getAuthors()),
                plugin -> plugin.getDescription().getDescription().orElse(null)
        );
    }

    @Override
    public PlayerPingProvider createPlayerPingProvider() {
        return new VelocityPlayerPingProvider(this.proxy);
    }

    @Override
    public PlatformInfo getPlatformInfo() {
        return new VelocityPlatformInfo(this.proxy);
    }
}
