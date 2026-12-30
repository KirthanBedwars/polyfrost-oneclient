

package me.lucko.spark.velocity;

import com.velocitypowered.api.proxy.ProxyServer;
import me.lucko.spark.common.platform.PlatformInfo;

public class VelocityPlatformInfo implements PlatformInfo {
    private final ProxyServer proxy;

    public VelocityPlatformInfo(ProxyServer proxy) {
        this.proxy = proxy;
    }

    @Override
    public Type getType() {
        return Type.PROXY;
    }

    @Override
    public String getName() {
        return "Velocity";
    }

    @Override
    public String getBrand() {
        return this.proxy.getVersion().getName();
    }

    @Override
    public String getVersion() {
        return this.proxy.getVersion().getVersion();
    }

    @Override
    public String getMinecraftVersion() {
        return null;
    }
}
