

package net.fabricmc.loom.test.integration.buildSrc.legacyMergedIntermediary

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.provider.Property

import net.fabricmc.loom.api.LoomGradleExtensionAPI
import net.fabricmc.loom.api.mappings.intermediate.IntermediateMappingsProvider
import net.fabricmc.loom.util.ZipUtils

class TestPlugin implements Plugin<Project> {
	@Override
	void apply(Project project) {
		LoomGradleExtensionAPI extension = project.getExtensions().getByName("loom")
		extension.setIntermediateMappingsProvider(LegacyIntermediaryProvider.class) {
			mappingPath.set(project.property("loom.test.legacyMergedIntermediary.mappingPath"))
		}
	}

	abstract static class LegacyIntermediaryProvider extends IntermediateMappingsProvider {
		final String name = "legacyMerged"

		abstract Property<String> getMappingPath();

		@Override
		void provide(Path tinyMappings) throws IOException {
			if (getMinecraftVersion().get() != "1.2.5") {
				throw new IllegalStateException("This plugin only supports Minecraft 1.2.5")
			}

			byte[] data = ZipUtils.unpack(Paths.get(getMappingPath().get()), "1.2.5-intermediary.tiny")
			Files.write(tinyMappings, data)
		}
	}
}
