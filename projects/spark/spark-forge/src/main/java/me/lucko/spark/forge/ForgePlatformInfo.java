

package me.lucko.spark.forge;

import me.lucko.spark.common.platform.PlatformInfo;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModInfo;
import net.minecraftforge.versions.forge.ForgeVersion;
import net.minecraftforge.versions.mcp.MCPVersion;

public class ForgePlatformInfo implements PlatformInfo {
    private final Type type;

    public ForgePlatformInfo(Type type) {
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
        return ModList.getModContainerById(ForgeVersion.MOD_ID)
                .map(ModContainer::getModInfo)
                .map(IModInfo::getDisplayName)
                .orElse("Forge");
    }

    @Override
    public String getVersion() {
        return ForgeVersion.getVersion();
    }

    @Override
    public String getMinecraftVersion() {
        return MCPVersion.getMCVersion();
    }
}
