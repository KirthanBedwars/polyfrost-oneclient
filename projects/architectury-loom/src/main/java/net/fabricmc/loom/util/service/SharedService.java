

package net.fabricmc.loom.util.service;

import java.io.Closeable;
import java.io.IOException;

public interface SharedService extends Closeable {
	@Override
	default void close() throws IOException {
	}
}
