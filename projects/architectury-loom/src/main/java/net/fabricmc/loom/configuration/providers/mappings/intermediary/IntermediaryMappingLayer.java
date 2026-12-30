

package net.fabricmc.loom.configuration.providers.mappings.intermediary;

import java.io.IOException;
import java.util.Collections;
import java.util.function.Supplier;

import net.fabricmc.loom.api.mappings.layered.MappingLayer;
import net.fabricmc.loom.api.mappings.layered.MappingsNamespace;
import net.fabricmc.mappingio.MappingVisitor;
import net.fabricmc.mappingio.adapter.MappingNsCompleter;
import net.fabricmc.mappingio.tree.MemoryMappingTree;

public record IntermediaryMappingLayer(Supplier<MemoryMappingTree> memoryMappingTree) implements MappingLayer {
	@Override
	public MappingsNamespace getSourceNamespace() {
		return MappingsNamespace.OFFICIAL;
	}

	@Override
	public void visit(MappingVisitor mappingVisitor) throws IOException {
		// Populate named with intermediary and add Add a "named" namespace
		MappingNsCompleter nsCompleter = new MappingNsCompleter(mappingVisitor, Collections.singletonMap(MappingsNamespace.NAMED.toString(), MappingsNamespace.INTERMEDIARY.toString()), true);

		memoryMappingTree.get().accept(nsCompleter);
	}
}
