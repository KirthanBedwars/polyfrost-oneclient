

package me.lucko.spark.paper.api;

public interface PaperScheduler {

    void executeAsync(Runnable task);

    void executeSync(Runnable task);

}
