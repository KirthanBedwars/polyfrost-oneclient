

package me.lucko.spark.neoforge;

import me.lucko.spark.common.tick.SimpleTickReporter;
import me.lucko.spark.common.tick.TickReporter;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public abstract class NeoForgeTickReporter extends SimpleTickReporter implements TickReporter {

    @Override
    public void start() {
        NeoForge.EVENT_BUS.register(this);
    }

    @Override
    public void close() {
        NeoForge.EVENT_BUS.unregister(this);
        super.close();
    }

    public static final class Server extends NeoForgeTickReporter {

        @SubscribeEvent
        public void onTickStart(ServerTickEvent.Pre e) {
            onStart();
        }

        @SubscribeEvent
        public void onTickEnd(ServerTickEvent.Post e) {
            onEnd();
        }
    }

    public static final class Client extends NeoForgeTickReporter {

        @SubscribeEvent
        public void onTickStart(ClientTickEvent.Pre e) {
            onStart();
        }

        @SubscribeEvent
        public void onTickEnd(ClientTickEvent.Post e) {
            onEnd();
        }
    }

}
