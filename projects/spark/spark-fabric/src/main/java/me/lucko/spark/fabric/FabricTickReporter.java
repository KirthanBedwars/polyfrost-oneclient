

package me.lucko.spark.fabric;

import me.lucko.spark.common.tick.SimpleTickReporter;
import me.lucko.spark.common.tick.TickReporter;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;

public abstract class FabricTickReporter extends SimpleTickReporter implements TickReporter {

    public static final class Server extends FabricTickReporter implements ServerTickEvents.StartTick, ServerTickEvents.EndTick {
        @Override
        public void onStartTick(MinecraftServer server) {
            onStart();
        }

        @Override
        public void onEndTick(MinecraftServer server) {
            onEnd();
        }

        @Override
        public void start() {
            ServerTickEvents.START_SERVER_TICK.register(this);
            ServerTickEvents.END_SERVER_TICK.register(this);
        }
    }

    public static final class Client extends FabricTickReporter implements ClientTickEvents.StartTick, ClientTickEvents.EndTick {
        @Override
        public void onStartTick(Minecraft client) {
            onStart();
        }

        @Override
        public void onEndTick(Minecraft client) {
            onEnd();
        }

        @Override
        public void start() {
            ClientTickEvents.START_CLIENT_TICK.register(this);
            ClientTickEvents.END_CLIENT_TICK.register(this);
        }
    }
}
