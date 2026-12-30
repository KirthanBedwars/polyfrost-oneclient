

package me.lucko.spark.sponge;

import me.lucko.spark.common.platform.PlatformInfo;
import org.spongepowered.api.Game;
import org.spongepowered.api.Platform;
import org.spongepowered.plugin.metadata.PluginMetadata;

public class SpongePlatformInfo implements PlatformInfo {
    private final Game game;

    public SpongePlatformInfo(Game game) {
        this.game = game;
    }

    @Override
    public Type getType() {
        return Type.SERVER;
    }

    @Override
    public String getName() {
        return "Sponge";
    }

    @Override
    public String getBrand() {
        PluginMetadata brandMetadata = this.game.platform().container(Platform.Component.IMPLEMENTATION).metadata();
        return brandMetadata.name().orElseGet(brandMetadata::id);
    }

    @Override
    public String getVersion() {
        return this.game.platform().container(Platform.Component.IMPLEMENTATION).metadata().version().toString();
    }

    @Override
    public String getMinecraftVersion() {
        return this.game.platform().minecraftVersion().name();
    }
}
