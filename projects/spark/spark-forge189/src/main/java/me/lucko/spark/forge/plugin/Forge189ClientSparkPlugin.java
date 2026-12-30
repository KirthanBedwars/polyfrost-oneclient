package me.lucko.spark.forge.plugin;

import me.lucko.spark.common.platform.PlatformInfo;
import me.lucko.spark.common.platform.world.WorldInfoProvider;
import me.lucko.spark.common.sampler.ThreadDumper;
import me.lucko.spark.common.tick.TickHook;
import me.lucko.spark.common.tick.TickReporter;
import me.lucko.spark.forge.Forge189CommandSender;
import me.lucko.spark.forge.Forge189PlatformInfo;
import me.lucko.spark.forge.Forge189SparkMod;
import me.lucko.spark.forge.Forge189TickHook;
import me.lucko.spark.forge.Forge189TickReporter;
import me.lucko.spark.forge.Forge189WorldInfoProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.util.stream.Stream;

public class Forge189ClientSparkPlugin extends Forge189SparkPlugin {

    public static void register(Forge189SparkMod mod) {
        Forge189ClientSparkPlugin plugin = new Forge189ClientSparkPlugin(mod, Minecraft.getMinecraft());
        plugin.enable();

        ClientCommandHandler.instance.registerCommand(plugin);
    }

    private final Minecraft minecraft;
    private final ThreadDumper gameThreadDumper;

    public Forge189ClientSparkPlugin(Forge189SparkMod mod, Minecraft minecraft) {
        super(mod);
        this.minecraft = minecraft;
        this.gameThreadDumper = new ThreadDumper.Specific(Thread.currentThread());
    }

    @Override
    public ThreadDumper getDefaultThreadDumper() {
        return this.gameThreadDumper;
    }

    @Override
    public boolean hasPermission(ICommandSender sender, String permission) {
        return true;
    }

    @Override
    public Stream<Forge189CommandSender> getCommandSenders() {
        return this.minecraft.thePlayer == null ? Stream.empty() : Stream.of(new Forge189CommandSender(this.minecraft.thePlayer, this));
    }

    @Override
    public TickHook createTickHook() {
        return new Forge189TickHook(TickEvent.Type.CLIENT);
    }

    @Override
    public TickReporter createTickReporter() {
        return new Forge189TickReporter(TickEvent.Type.CLIENT);
    }

    @Override
    public WorldInfoProvider createWorldInfoProvider() {
        return new Forge189WorldInfoProvider.Client(this.minecraft);
    }

    @Override
    public void executeSync(Runnable task) {
        this.minecraft.addScheduledTask(task);
    }

    @Override
    public PlatformInfo getPlatformInfo() {
        return new Forge189PlatformInfo(PlatformInfo.Type.CLIENT);
    }

    @Override
    public String getCommandName() {
        return "sparkc";
    }

}
