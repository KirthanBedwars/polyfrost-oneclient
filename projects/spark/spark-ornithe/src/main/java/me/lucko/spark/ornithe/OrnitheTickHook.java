

package me.lucko.spark.ornithe;

import me.lucko.spark.common.tick.AbstractTickHook;
import me.lucko.spark.common.tick.TickHook;

import java.util.Set;

public class OrnitheTickHook extends AbstractTickHook implements TickHook {
    private final Set<Runnable> tickStartListeners;
    private final Runnable listener = this::onTick;

    public OrnitheTickHook(Set<Runnable> tickStartListeners) {
        this.tickStartListeners = tickStartListeners;
    }

    @Override
    public void start() {
        this.tickStartListeners.add(this.listener);
    }

    @Override
    public void close() {
        this.tickStartListeners.remove(this.listener);
    }

}
