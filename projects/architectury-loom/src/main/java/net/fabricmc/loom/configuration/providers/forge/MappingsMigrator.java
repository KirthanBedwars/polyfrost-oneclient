

package net.fabricmc.loom.configuration.providers.forge;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.gradle.api.Project;

import net.fabricmc.loom.configuration.providers.minecraft.MinecraftProvider;

public interface MappingsMigrator {
	long setup(Project project, MinecraftProvider minecraftProvider, Path cache, Path rawMappings, boolean hasSrg, boolean hasMojang) throws IOException;

	void migrate(Project project, List<MappingsEntry> entries) throws IOException;

	record MappingsEntry(Path path) {
	}
}
