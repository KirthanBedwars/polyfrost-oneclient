

package me.lucko.spark.fabric;

import me.lucko.spark.common.platform.PlatformInfo;
import net.fabricmc.loader.api.FabricLoader;

import java.util.Optional;

public class FabricPlatformInfo implements PlatformInfo {
    private final Type type;

    public FabricPlatformInfo(Type type) {
        this.type = type;
    }

    @Override
    public Type getType() {
        return this.type;
    }

    @Override
    public String getName() {
        return "Fabric";
    }

    @Override
    public String getBrand() {
        return FabricLoader.getInstance().getModContainer("fabric")
                .map(container -> container.getMetadata().getName())
                .orElse("Fabric");
    }

    @Override
    public String getVersion() {
        return getModVersion("fabricloader").orElse("unknown");
    }

    @Override
    public String getMinecraftVersion() {
        return getModVersion("minecraft").orElse(null);
    }

    private Optional<String> getModVersion(String mod) {
        return FabricLoader.getInstance().getModContainer(mod).map(container -> container.getMetadata().getVersion().getFriendlyString());
    }
}
