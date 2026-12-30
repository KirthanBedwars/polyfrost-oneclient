

package me.lucko.spark.bungeecord;

import me.lucko.spark.common.platform.PlatformInfo;
import net.md_5.bungee.api.ProxyServer;

public class BungeeCordPlatformInfo implements PlatformInfo {
    private final ProxyServer proxy;

    public BungeeCordPlatformInfo(ProxyServer proxy) {
        this.proxy = proxy;
    }

    @Override
    public Type getType() {
        return Type.PROXY;
    }

    @Override
    public String getName() {
        return "BungeeCord";
    }

    @Override
    public String getBrand() {
        return this.proxy.getName();
    }

    @Override
    public String getVersion() {
        return this.proxy.getVersion();
    }

    @Override
    public String getMinecraftVersion() {
        return null;
    }
}
