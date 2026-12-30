

package net.fabricmc.loom.configuration.providers.mappings.mojmap;

import net.fabricmc.loom.api.mappings.layered.spec.MojangMappingsSpecBuilder;

public class MojangMappingsSpecBuilderImpl implements MojangMappingsSpecBuilder {
	private boolean nameSyntheticMembers = false;

	private MojangMappingsSpecBuilderImpl() {
	}

	public static MojangMappingsSpecBuilderImpl builder() {
		return new MojangMappingsSpecBuilderImpl();
	}

	@Override
	public MojangMappingsSpecBuilder setNameSyntheticMembers(boolean value) {
		nameSyntheticMembers = value;
		return this;
	}

	@Override
	public boolean getNameSyntheticMembers() {
		return nameSyntheticMembers;
	}

	public MojangMappingsSpec build(MojangMappingsSpec.SilenceLicenseSupplier supplier) {
		return new MojangMappingsSpec(supplier, nameSyntheticMembers);
	}
}
