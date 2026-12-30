

package net.fabricmc.loom.util;

import java.io.OutputStream;
import java.util.function.Consumer;

/**
 * Created by covers1624 on 20/12/18.
 */
public class ConsumingOutputStream extends OutputStream {
	private final Consumer<String> consumer;

	private StringBuilder buffer = new StringBuilder();

	public ConsumingOutputStream(Consumer<String> consumer) {
		this.consumer = consumer;
	}

	@Override
	public void write(int b) {
		char ch = (char) (b & 0xFF);
		buffer.append(ch);

		if (ch == '\n' || ch == '\r') {
			flush();
		}
	}

	@Override
	public void flush() {
		String str = buffer.toString();

		if (str.endsWith("\r") || str.endsWith("\n")) {
			str = str.trim();

			if (!str.isEmpty()) {
				consumer.accept(str);
			}

			buffer = new StringBuilder();
		}
	}
}
