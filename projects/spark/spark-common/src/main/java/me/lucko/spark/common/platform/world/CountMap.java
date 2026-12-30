

package me.lucko.spark.common.platform.world;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A map of (key) -> count.
 *
 * @param <T> the key type
 */
public interface CountMap<T> {

    /**
     * Increment the counter for the given key
     *
     * @param key the key
     */
    void increment(T key);

    /**
     * Add to the counter for the given key
     *
     * @param key the key
     */
    void add(T key, int delta);

    AtomicInteger total();

    Map<T, AtomicInteger> asMap();

    /**
     * A simple {@link CountMap} backed by the provided {@link Map}
     *
     * @param <T> the key type
     */
    class Simple<T> implements CountMap<T> {
        private final Map<T, AtomicInteger> counts;
        private final AtomicInteger total;

        public Simple(Map<T, AtomicInteger> counts) {
            this.counts = counts;
            this.total = new AtomicInteger();
        }

        @Override
        public void increment(T key) {
            AtomicInteger counter = this.counts.get(key);
            if (counter == null) {
                counter = new AtomicInteger();
                this.counts.put(key, counter);
            }
            counter.incrementAndGet();
            this.total.incrementAndGet();
        }

        @Override
        public void add(T key, int delta) {
            AtomicInteger counter = this.counts.get(key);
            if (counter == null) {
                counter = new AtomicInteger();
                this.counts.put(key, counter);
            }
            counter.addAndGet(delta);
            this.total.addAndGet(delta);
        }

        @Override
        public AtomicInteger total() {
            return this.total;
        }

        @Override
        public Map<T, AtomicInteger> asMap() {
            return this.counts;
        }
    }

    /**
     * A {@link CountMap} backed by an {@link EnumMap}.
     *
     * @param <T> the key type - must be an enum
     */
    class EnumKeyed<T extends Enum<T>> extends Simple<T> {
        public EnumKeyed(Class<T> keyClass) {
            super(new EnumMap<>(keyClass));
        }
    }

}
