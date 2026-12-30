

package net.fabricmc.loom.configuration.providers.mappings.parchment;

import net.fabricmc.loom.api.mappings.layered.spec.FileSpec;
import net.fabricmc.loom.api.mappings.layered.spec.ParchmentMappingsSpecBuilder;

public class ParchmentMappingsSpecBuilderImpl implements ParchmentMappingsSpecBuilder {
	private final FileSpec fileSpec;

	private boolean removePrefix;

	private ParchmentMappingsSpecBuilderImpl(FileSpec fileSpec) {
		this.fileSpec = fileSpec;
	}

	public static ParchmentMappingsSpecBuilderImpl builder(FileSpec fileSpec) {
		return new ParchmentMappingsSpecBuilderImpl(fileSpec);
	}

	@Override
	public ParchmentMappingsSpecBuilder setRemovePrefix(boolean removePrefix) {
		this.removePrefix = removePrefix;
		return this;
	}

	public ParchmentMappingsSpec build() {
		return new ParchmentMappingsSpec(fileSpec, removePrefix);
	}
}
