

package net.fabricmc.loom.configuration.providers.mappings;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.jetbrains.annotations.NotNull;

import net.fabricmc.loom.api.mappings.intermediate.IntermediateMappingsProvider;

/**
 * A bit of a hack, creates an empty intermediary mapping file to be used for mc versions without any intermediate mappings.
 */
public abstract class NoOpIntermediateMappingsProvider extends IntermediateMappingsProvider {
	private static final String HEADER_OFFICIAL_MERGED = "tiny\t2\t0\tofficial\tintermediary";
	private static final String HEADER_OFFICIAL_LEGACY_MERGED = "tiny\t2\t0\tintermediary\tclientOfficial\tserverOfficial\t";

	@Override
	public void provide(Path tinyMappings) throws IOException {
		Files.writeString(tinyMappings, getIsLegacyMinecraft().get() ? HEADER_OFFICIAL_LEGACY_MERGED : HEADER_OFFICIAL_MERGED, StandardCharsets.UTF_8);
	}

	@Override
	public @NotNull String getName() {
		return "empty-intermediate";
	}
}
