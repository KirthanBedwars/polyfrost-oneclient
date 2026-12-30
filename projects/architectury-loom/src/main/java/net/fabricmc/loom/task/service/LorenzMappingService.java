

package net.fabricmc.loom.task.service;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

import dev.architectury.loom.util.MappingOption;
import org.cadixdev.lorenz.MappingSet;

import net.fabricmc.loom.api.mappings.layered.MappingsNamespace;
import net.fabricmc.loom.configuration.providers.mappings.MappingConfiguration;
import net.fabricmc.loom.util.service.SharedService;
import net.fabricmc.loom.util.service.SharedServiceManager;
import net.fabricmc.lorenztiny.TinyMappingsReader;
import net.fabricmc.mappingio.tree.MemoryMappingTree;

public final class LorenzMappingService implements SharedService {
	private MappingSet mappings;

	public LorenzMappingService(MappingSet mappings) {
		this.mappings = mappings;
	}

	public static synchronized LorenzMappingService create(SharedServiceManager sharedServiceManager, MappingConfiguration mappingConfiguration, MappingsNamespace from, MappingsNamespace to) {
		return sharedServiceManager.getOrCreateService(mappingConfiguration.getBuildServiceName("LorenzMappingService", from.toString(), to.toString()), () -> {
			MappingOption mappingOption = MappingOption.DEFAULT;

			if (from == MappingsNamespace.SRG || to == MappingsNamespace.SRG) {
				mappingOption = MappingOption.WITH_SRG;
			} else if (from == MappingsNamespace.MOJANG || to == MappingsNamespace.MOJANG) {
				mappingOption = MappingOption.WITH_MOJANG;
			}

			MemoryMappingTree m = mappingConfiguration.getMappingsService(sharedServiceManager, mappingOption).getMappingTree();

			try {
				try (var reader = new TinyMappingsReader(m, from.toString(), to.toString())) {
					return new LorenzMappingService(reader.read());
				}
			} catch (IOException e) {
				throw new UncheckedIOException("Failed to read lorenz mappings", e);
			}
		});
	}

	@Override
	public void close() throws IOException {
		this.mappings = null;
	}

	public MappingSet mappings() {
		return Objects.requireNonNull(mappings);
	}
}
