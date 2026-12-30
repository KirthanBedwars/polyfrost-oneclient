

package net.fabricmc.loom.configuration.providers.mappings.utils;

import java.nio.file.Path;
import java.util.Objects;

import org.gradle.api.artifacts.MinimalExternalModuleDependency;

import net.fabricmc.loom.api.mappings.layered.MappingContext;
import net.fabricmc.loom.api.mappings.layered.spec.FileSpec;

public record MinimalExternalModuleDependencyFileSpec(MinimalExternalModuleDependency dependency) implements FileSpec {
	@Override
	public Path get(MappingContext context) {
		return context.resolveDependency(dependency);
	}

	@Override
	public int hashCode() {
		return Objects.hash(dependency.getModule().getGroup(), dependency.getModule().getName(), dependency.getVersionConstraint());
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof MinimalExternalModuleDependencyFileSpec other) {
			return other.dependency().equals(this.dependency());
		}

		return false;
	}
}
