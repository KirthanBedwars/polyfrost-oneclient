

package net.fabricmc.loom.api.mappings.layered.spec;

public interface MojangMappingsSpecBuilder {
	/**
	 * When enabled synthetic fields and methods will be mapped to name specified in the official mojang mappings.
	 *
	 * <p>When disabled synthetic fields and methods will not be mapped leaving them with their intermediary name.
	 */
	MojangMappingsSpecBuilder setNameSyntheticMembers(boolean value);

	boolean getNameSyntheticMembers();
}
