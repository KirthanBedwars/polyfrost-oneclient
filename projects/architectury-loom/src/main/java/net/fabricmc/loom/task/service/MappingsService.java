

package net.fabricmc.loom.task.service;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;

import org.gradle.api.Project;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.configuration.providers.mappings.MappingConfiguration;
import net.fabricmc.loom.util.TinyRemapperHelper;
import net.fabricmc.loom.util.service.SharedService;
import net.fabricmc.loom.util.service.SharedServiceManager;
import net.fabricmc.mappingio.MappingReader;
import net.fabricmc.mappingio.tree.MemoryMappingTree;
import net.fabricmc.tinyremapper.IMappingProvider;

public final class MappingsService implements SharedService {
	private record Options(Path mappingsFile, String from, String to, boolean remapLocals) { }

	public static synchronized MappingsService create(SharedServiceManager sharedServiceManager, String name, Path mappingsFile, String from, String to, boolean remapLocals) {
		final Options options = new Options(mappingsFile, from, to, remapLocals);
		final String id = name + options.hashCode();
		return sharedServiceManager.getOrCreateService(id, () -> new MappingsService(options));
	}

	public static MappingsService createDefault(Project project, SharedServiceManager serviceManager, String from, String to) {
		final MappingConfiguration mappingConfiguration = LoomGradleExtension.get(project).getMappingConfiguration();

		final String name = mappingConfiguration.getBuildServiceName("mappingsProvider", from, to);
		return MappingsService.create(serviceManager, name, LoomGradleExtension.get(project).getPlatformMappingFile(), from, to, false);
	}

	private final Options options;

	public MappingsService(Options options) {
		this.options = options;
	}

	private IMappingProvider mappingProvider = null;
	private MemoryMappingTree memoryMappingTree = null;

	public synchronized IMappingProvider getMappingsProvider() {
		if (mappingProvider == null) {
			try {
				mappingProvider = TinyRemapperHelper.create(
						options.mappingsFile(),
						options.from(),
						options.to(),
						options.remapLocals()
				);
			} catch (IOException e) {
				throw new UncheckedIOException("Failed to read mappings from: " + options.mappingsFile(), e);
			}
		}

		return mappingProvider;
	}

	public synchronized MemoryMappingTree getMemoryMappingTree() {
		if (memoryMappingTree == null) {
			memoryMappingTree = new MemoryMappingTree();

			try {
				MappingReader.read(options.mappingsFile(), memoryMappingTree);
			} catch (IOException e) {
				throw new UncheckedIOException("Failed to read mappings from: " + options.mappingsFile(), e);
			}
		}

		return memoryMappingTree;
	}

	public String getFromNamespace() {
		return options.from();
	}

	public String getToNamespace() {
		return options.to();
	}

	@Override
	public void close() {
		mappingProvider = null;
	}
}
