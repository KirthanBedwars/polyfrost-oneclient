

package net.fabricmc.loom.util;

import java.io.IOException;

public interface IOStringConsumer {
	void accept(String data) throws IOException;
}
