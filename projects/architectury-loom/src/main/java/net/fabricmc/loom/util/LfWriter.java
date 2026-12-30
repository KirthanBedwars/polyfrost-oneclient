

package net.fabricmc.loom.util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;

/**
 * A {@link BufferedWriter} that writes {@code \n} (LF) instead of {@link System#lineSeparator()}.
 */
public class LfWriter extends BufferedWriter {
	public LfWriter(Writer out) {
		super(out);
	}

	@Override
	public void newLine() throws IOException {
		write('\n');
	}
}
