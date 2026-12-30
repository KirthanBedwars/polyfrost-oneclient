

package me.lucko.spark.ornithe;

import me.lucko.spark.common.tick.SimpleTickReporter;
import me.lucko.spark.common.tick.TickReporter;

import java.util.Set;

public class OrnitheTickReporter extends SimpleTickReporter implements TickReporter {
    private final Set<Runnable> tickStartListeners;
    private final Set<Runnable> tickEndListeners;
    private final Runnable startListener = this::onStart;
    private final Runnable endListener = this::onEnd;

    public OrnitheTickReporter(Set<Runnable> tickStartListeners, Set<Runnable> tickEndListeners) {
        this.tickStartListeners = tickStartListeners;
        this.tickEndListeners = tickEndListeners;
    }

    @Override
    public void start() {
        this.tickStartListeners.add(this.startListener);
        this.tickEndListeners.add(this.endListener);
    }

    @Override
    public void close() {
        this.tickStartListeners.remove(this.startListener);
        this.tickEndListeners.remove(this.endListener);
        super.close();
    }

}
