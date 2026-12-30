

package net.fabricmc.loom.configuration.processors;

import net.fabricmc.loom.api.mappings.layered.MappingsNamespace;
import net.fabricmc.loom.api.processor.MappingProcessorContext;
import net.fabricmc.loom.configuration.ConfigContext;
import net.fabricmc.loom.util.LazyCloseable;
import net.fabricmc.tinyremapper.TinyRemapper;

public record MappingProcessorContextImpl(ConfigContext configContext) implements MappingProcessorContext {
	@Override
	public LazyCloseable<TinyRemapper> createRemapper(MappingsNamespace from, MappingsNamespace to) {
		return ContextImplHelper.createRemapper(configContext, from, to);
	}
}
