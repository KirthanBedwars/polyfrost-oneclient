

package me.lucko.spark.neoforge;

import me.lucko.spark.common.tick.AbstractTickHook;
import me.lucko.spark.common.tick.TickHook;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public abstract class NeoForgeTickHook extends AbstractTickHook implements TickHook {
    @Override
    public void start() {
        NeoForge.EVENT_BUS.register(this);
    }

    @Override
    public void close() {
        NeoForge.EVENT_BUS.unregister(this);
    }

    public static final class Server extends NeoForgeTickHook {

        @SubscribeEvent
        public void onTickStart(ServerTickEvent.Pre e) {
            onTick();
        }
    }

    public static final class Client extends NeoForgeTickHook {

        @SubscribeEvent
        public void onTickStart(ClientTickEvent.Pre e) {
            onTick();
        }
    }

}
