

package net.fabricmc.loom.api.mappings.layered;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import org.jetbrains.annotations.ApiStatus;

import net.fabricmc.mappingio.MappingVisitor;

@ApiStatus.Experimental
public interface MappingLayer {
	void visit(MappingVisitor mappingVisitor) throws IOException;

	default MappingsNamespace getSourceNamespace() {
		return MappingsNamespace.NAMED;
	}

	/**
	 * Provides a list of layer classes that this mapping layer depends on. If such a layer is not present an Exception will be thrown when trying to resolve the layer.
	 * @return A list of MappingLayer classes to depend on.
	 */
	default List<Class<? extends MappingLayer>> dependsOn() {
		return Collections.emptyList();
	}
}
