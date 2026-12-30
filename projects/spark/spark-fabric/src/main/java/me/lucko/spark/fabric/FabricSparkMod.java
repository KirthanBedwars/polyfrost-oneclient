

package me.lucko.spark.fabric;

import com.mojang.brigadier.CommandDispatcher;
import me.lucko.spark.fabric.plugin.FabricClientSparkPlugin;
import me.lucko.spark.fabric.plugin.FabricServerSparkPlugin;
import me.lucko.spark.minecraft.SparkMinecraftMod;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands.CommandSelection;
import net.minecraft.server.MinecraftServer;

import java.nio.file.Path;
import java.util.Objects;

public class FabricSparkMod implements ModInitializer, SparkMinecraftMod {
    private static FabricSparkMod mod;

    private ModContainer container;
    private Path configDirectory;

    private FabricServerSparkPlugin activeServerPlugin = null;

    @Override
    public void onInitialize() {
        FabricSparkMod.mod = this;

        FabricLoader loader = FabricLoader.getInstance();
        this.container = loader.getModContainer("spark")
                .orElseThrow(() -> new IllegalStateException("Unable to get container for spark"));
        this.configDirectory = loader.getConfigDir().resolve("spark");

        // server event hooks
        ServerLifecycleEvents.SERVER_STARTING.register(this::initializeServer);
        ServerLifecycleEvents.SERVER_STOPPING.register(this::onServerStopping);
        CommandRegistrationCallback.EVENT.register(this::onServerCommandRegister);
    }

    // client (called by entrypoint defined in fabric.mod.json)
    public static void initializeClient() {
        Objects.requireNonNull(FabricSparkMod.mod, "mod");
        FabricClientSparkPlugin.init(FabricSparkMod.mod, Minecraft.getInstance());
    }

    // server
    public void initializeServer(MinecraftServer server) {
        this.activeServerPlugin = FabricServerSparkPlugin.init(this, server);
    }

    public void onServerStopping(MinecraftServer stoppingServer) {
        if (this.activeServerPlugin != null) {
            this.activeServerPlugin.disable();
            this.activeServerPlugin = null;
        }
    }

    public void onServerCommandRegister(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ctx, CommandSelection env) {
        if (this.activeServerPlugin != null) {
            this.activeServerPlugin.registerCommands(dispatcher);
        }
    }

    @Override
    public String getVersion() {
        return this.container.getMetadata().getVersion().getFriendlyString();
    }

    @Override
    public Path getConfigDirectory() {
        if (this.configDirectory == null) {
            throw new IllegalStateException("Config directory not set");
        }
        return this.configDirectory;
    }
}
