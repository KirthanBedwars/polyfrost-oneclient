

package net.fabricmc.loom.configuration.providers.mappings.parchment;

import net.fabricmc.loom.api.mappings.layered.spec.FileSpec;
import net.fabricmc.loom.api.mappings.layered.MappingContext;
import net.fabricmc.loom.api.mappings.layered.spec.MappingsSpec;

public record ParchmentMappingsSpec(FileSpec fileSpec, boolean removePrefix) implements MappingsSpec<ParchmentMappingLayer> {
	@Override
	public ParchmentMappingLayer createLayer(MappingContext context) {
		return new ParchmentMappingLayer(fileSpec.get(context), removePrefix());
	}
}
