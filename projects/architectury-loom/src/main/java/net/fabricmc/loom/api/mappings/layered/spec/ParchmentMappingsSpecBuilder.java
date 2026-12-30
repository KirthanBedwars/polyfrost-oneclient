

package net.fabricmc.loom.api.mappings.layered.spec;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public interface ParchmentMappingsSpecBuilder {
	/**
	 * When enabled the "p" prefix will be stripped from parameter names.
	 */
	ParchmentMappingsSpecBuilder setRemovePrefix(boolean removePrefix);
}
