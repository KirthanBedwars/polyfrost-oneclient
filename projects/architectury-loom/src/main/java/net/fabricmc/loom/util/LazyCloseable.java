

package net.fabricmc.loom.util;

import java.io.Closeable;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.function.Supplier;

// Not thread safe
public class LazyCloseable<T> implements Closeable {
	private final Supplier<T> valueSupplier;
	private final Consumer<T> closeConsumer;
	private T value;

	public LazyCloseable(Supplier<T> valueSupplier, Consumer<T> closeConsumer) {
		this.valueSupplier = valueSupplier;
		this.closeConsumer = closeConsumer;
	}

	public T get() {
		if (value == null) {
			value = valueSupplier.get();
		}

		return value;
	}

	@Override
	public void close() throws IOException {
		if (value != null) {
			closeConsumer.accept(value);
			value = null;
		}
	}
}
