

package net.fabricmc.loom.util;

import java.io.PrintStream;

import org.apache.commons.io.output.NullOutputStream;
import org.jetbrains.annotations.NotNull;

public class LoggerFilter {
	public static void replaceSystemOut() {
		try {
			PrintStream previous = System.out;
			System.setOut(new PrintStream(previous) {
				@Override
				public PrintStream printf(@NotNull String format, Object... args) {
					if (format.equals("unknown invokedynamic bsm: %s/%s%s (tag=%d iif=%b)%n")) {
						return this;
					}

					return super.printf(format, args);
				}
			});
		} catch (SecurityException ignored) {
			// Failed to replace logger filter, just ignore
		}
	}

	public static <T extends Throwable> void withSystemOutAndErrSuppressed(CheckedRunnable<T> block) throws T {
		PrintStream previousOut = System.out;
		PrintStream previousErr = System.err;

		try {
			System.setOut(new PrintStream(NullOutputStream.NULL_OUTPUT_STREAM));
			System.setErr(new PrintStream(NullOutputStream.NULL_OUTPUT_STREAM));
		} catch (SecurityException ignored) {
			// Failed to replace logger, just ignore
		}

		try {
			block.run();
		} finally {
			try {
				System.setOut(previousOut);
				System.setErr(previousErr);
			} catch (SecurityException ignored) {
				// Failed to replace logger, just ignore
			}
		}
	}

	public interface CheckedRunnable<T extends Throwable> {
		void run() throws T;
	}
}
