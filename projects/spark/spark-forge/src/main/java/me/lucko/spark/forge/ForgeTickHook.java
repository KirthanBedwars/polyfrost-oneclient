

package me.lucko.spark.forge;

import me.lucko.spark.common.tick.AbstractTickHook;
import me.lucko.spark.common.tick.TickHook;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.listener.EventListener;
import org.jspecify.annotations.NonNull;

public abstract class ForgeTickHook extends AbstractTickHook implements TickHook {
    private final EventBus<? extends @NonNull TickEvent> bus;
    private EventListener listener;

    protected ForgeTickHook(EventBus<? extends @NonNull TickEvent> bus) {
        this.bus = bus;
    }

    public void onTick(TickEvent e) {
        onTick();
    }

    @Override
    public void start() {
        this.listener = this.bus.addListener(this::onTick);
    }

    @Override
    public void close() {
        if (this.listener != null) {
            this.bus.removeListener(this.listener);
            this.listener = null;
        }
    }

    public static final class Server extends ForgeTickHook {
        public Server() {
            super(TickEvent.ServerTickEvent.Pre.BUS);
        }
    }

    public static final class Client extends ForgeTickHook {
        public Client() {
            super(TickEvent.ClientTickEvent.Pre.BUS);
        }
    }

}
