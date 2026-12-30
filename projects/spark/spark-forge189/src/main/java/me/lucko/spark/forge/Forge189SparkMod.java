package me.lucko.spark.forge;

import me.lucko.spark.common.SparkBuildInfo;
import me.lucko.spark.forge.plugin.Forge189ClientSparkPlugin;
import me.lucko.spark.forge.plugin.Forge189ServerSparkPlugin;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.relauncher.Side;

import java.nio.file.Path;

@Mod(
        modid = "spark",
        name = "spark",
        version = SparkBuildInfo.VERSION,
        acceptedMinecraftVersions = "[1.8.9]",
        acceptableRemoteVersions = "*"
)
public class Forge189SparkMod {

    private Path configDirectory;
    private Forge189ServerSparkPlugin activeServerPlugin;

    public String getVersion() {
        return SparkBuildInfo.VERSION;
    }

    @EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        this.configDirectory = e.getModConfigurationDirectory().toPath();
    }

    @EventHandler
    public void clientInit(FMLInitializationEvent e) {
        if (e.getSide() == Side.CLIENT) {
            Forge189ClientSparkPlugin.register(this);
        }
    }

    @EventHandler
    public void serverInit(FMLServerStartingEvent e) {
        this.activeServerPlugin = Forge189ServerSparkPlugin.register(this, e);
    }

    @EventHandler
    public void serverStop(FMLServerStoppingEvent e) {
        if (this.activeServerPlugin != null) {
            this.activeServerPlugin.disable();
            this.activeServerPlugin = null;
        }
    }

    public Path getConfigDirectory() {
        if (this.configDirectory == null) {
            throw new IllegalStateException("Config directory not set");
        }
        return this.configDirectory;
    }
}
