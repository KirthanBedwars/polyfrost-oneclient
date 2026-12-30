

package net.fabricmc.loom.util.function;

import java.io.IOException;

/**
 * Like Consumer, but can throw IOException.
 *
 * @param <A> the result type
 */
@FunctionalInterface
public interface IoConsumer<A> {
	void accept(A a) throws IOException;
}
