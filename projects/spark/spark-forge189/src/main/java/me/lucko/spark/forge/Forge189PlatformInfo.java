package me.lucko.spark.forge;

import me.lucko.spark.common.platform.PlatformInfo;
import net.minecraftforge.common.ForgeVersion;

public class Forge189PlatformInfo implements PlatformInfo {
    private final Type type;

    public Forge189PlatformInfo(Type type) {
        this.type = type;
    }

    @Override
    public Type getType() {
        return this.type;
    }

    @Override
    public String getName() {
        return "Forge";
    }

    @Override
    public String getBrand() {
        return "Forge";
    }

    @Override
    public String getVersion() {
        return ForgeVersion.getVersion();
    }

    @Override
    public String getMinecraftVersion() {
        return "1.8.9";
    }
}
