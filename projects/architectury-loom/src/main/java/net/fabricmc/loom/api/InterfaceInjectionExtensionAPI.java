

package net.fabricmc.loom.api;

import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.SourceSet;

public interface InterfaceInjectionExtensionAPI {
	/**
	 * When true loom will inject interfaces declared in dependency mod manifests into the minecraft jar file.
	 * This is used to expose interfaces that are implemented on Minecraft classes by mixins at runtime
	 * in the dev environment.
	 *
	 * @return the property controlling interface injection.
	 */
	Property<Boolean> getEnableDependencyInterfaceInjection();

	Property<Boolean> getIsEnabled();

	/**
	 * @deprecated now uses the source sets defined in {@link LoomGradleExtensionAPI#getMods()}
	 */
	@Deprecated(forRemoval = true)
	ListProperty<SourceSet> getInterfaceInjectionSourceSets();

	default boolean isEnabled() {
		return getIsEnabled().get();
	}
}
