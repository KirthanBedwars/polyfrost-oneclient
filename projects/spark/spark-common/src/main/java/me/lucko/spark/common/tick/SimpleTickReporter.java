

package me.lucko.spark.common.tick;

public abstract class SimpleTickReporter extends AbstractTickReporter {
    private boolean closed = false;
    private long start = 0;

    protected void onStart() {
        if (this.closed) {
            return;
        }

        this.start = System.nanoTime();
    }

    protected void onEnd() {
        if (this.closed || this.start == 0) {
            return;
        }

        double duration = (System.nanoTime() - this.start) / 1000000d;
        onTick(duration);
    }

    @Override
    public void close() {
        this.closed = true;
    }
}
