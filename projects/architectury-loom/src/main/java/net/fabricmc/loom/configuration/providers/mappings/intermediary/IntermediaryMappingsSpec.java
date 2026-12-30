

package net.fabricmc.loom.configuration.providers.mappings.intermediary;

import net.fabricmc.loom.api.mappings.layered.MappingContext;
import net.fabricmc.loom.api.mappings.layered.spec.MappingsSpec;

public record IntermediaryMappingsSpec() implements MappingsSpec<IntermediaryMappingLayer> {
	@Override
	public IntermediaryMappingLayer createLayer(MappingContext context) {
		return new IntermediaryMappingLayer(context.intermediaryTree());
	}
}
