

package me.lucko.spark.common.tick;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class AbstractTickHook implements TickHook {

    private final Set<Callback> tasks = new CopyOnWriteArraySet<>();
    private int tick = 0;

    protected void onTick() {
        for (Callback r : this.tasks) {
            r.onTick(this.tick);
        }
        this.tick++;
    }

    @Override
    public int getCurrentTick() {
        return this.tick;
    }

    @Override
    public void addCallback(Callback runnable) {
        this.tasks.add(runnable);
    }

    @Override
    public void removeCallback(Callback runnable) {
        this.tasks.remove(runnable);
    }

}
