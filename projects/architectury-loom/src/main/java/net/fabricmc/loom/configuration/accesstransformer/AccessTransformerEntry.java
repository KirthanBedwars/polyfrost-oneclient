

package net.fabricmc.loom.configuration.accesstransformer;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import net.fabricmc.loom.util.Constants;
import net.fabricmc.loom.util.fmj.FabricModJson;

public interface AccessTransformerEntry {
	Reader openReader() throws IOException;

	record Standalone(Path path, String hash) implements AccessTransformerEntry {
		@Override
		public Reader openReader() throws IOException {
			return Files.newBufferedReader(path);
		}

		@Override
		public String toString() {
			return path.toString();
		}
	}

	record Mod(FabricModJson fmj, String hash) implements AccessTransformerEntry {
		@Override
		public Reader openReader() throws IOException {
			final byte[] bytes = fmj.getSource().read(Constants.Forge.ACCESS_TRANSFORMER_PATH);
			return new InputStreamReader(new ByteArrayInputStream(bytes), StandardCharsets.UTF_8);
		}

		@Override
		public String toString() {
			return fmj.toString();
		}
	}
}
