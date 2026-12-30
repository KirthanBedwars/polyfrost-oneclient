

package net.fabricmc.loom.decompilers;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Map;

// This is an internal interface to loom, DO NOT USE this in your own plugins.
public interface LoomInternalDecompiler {
	void decompile(Context context);

	interface Context {
		Path compiledJar();

		Path sourcesDestination();

		Path linemapDestination();

		int numberOfThreads();

		Path javaDocs();

		Collection<Path> libraries();

		Logger logger();

		Map<String, String> options();

		byte[] unpackZip(Path zip, String path) throws IOException;
	}

	interface Logger {
		void accept(String data) throws IOException;

		void error(String msg);
	}
}
