

package me.lucko.spark.fabric;

import me.lucko.spark.common.tick.AbstractTickHook;
import me.lucko.spark.common.tick.TickHook;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;

public abstract class FabricTickHook extends AbstractTickHook implements TickHook {
    protected boolean closed = false;

    @Override
    protected void onTick() {
        if (!this.closed) {
            super.onTick();
        }
    }

    @Override
    public void close() {
        this.closed = true;
    }

    public static final class Server extends FabricTickHook implements ServerTickEvents.StartTick {
        @Override
        public void onStartTick(MinecraftServer minecraftServer) {
            onTick();
        }

        @Override
        public void start() {
            ServerTickEvents.START_SERVER_TICK.register(this);
        }
    }

    public static final class Client extends FabricTickHook implements ClientTickEvents.StartTick {
        @Override
        public void onStartTick(Minecraft minecraftClient) {
            onTick();
        }

        @Override
        public void start() {
            ClientTickEvents.START_CLIENT_TICK.register(this);
        }
    }
}
