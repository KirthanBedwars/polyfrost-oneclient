

package net.fabricmc.loom.api.mappings.layered.spec;

import org.jetbrains.annotations.ApiStatus;

import net.fabricmc.loom.api.mappings.layered.MappingContext;
import net.fabricmc.loom.api.mappings.layered.MappingLayer;

/**
 * A MappingsSpec is an immutable set of data used to create the MappingLayer.
 *
 * <p>The hashCode is used to generate a hash of the full layered mapping spec, used to cache.
 *
 * <p>Commonly implemented as a record
 */
@ApiStatus.Experimental
public interface MappingsSpec<L extends MappingLayer> {
	L createLayer(MappingContext context);
}
