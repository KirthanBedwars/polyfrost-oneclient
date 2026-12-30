

package me.lucko.spark.ornithe;

import me.lucko.spark.common.platform.PlatformInfo;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;

public class OrnithePlatformInfo implements PlatformInfo {
    private final Type type;

    public OrnithePlatformInfo(Type type) {
        this.type = type;
    }

    @Override
    public Type getType() {
        return this.type;
    }

    @Override
    public String getName() {
        return "Ornithe";
    }

    @Override
    public String getBrand() {
        return "Ornithe";
    }

    @Override
    public String getVersion() {
        return FabricLoader.getInstance().getModContainer("fabricloader")
                .map(ModContainer::getMetadata)
                .map(metadata -> metadata.getVersion().getFriendlyString())
                .orElse("unknown");
    }

    @Override
    public String getMinecraftVersion() {
        return "1.8.9";
    }
}
