

package net.fabricmc.loom.configuration.providers.forge;

import java.io.File;
import java.util.Collections;
import java.util.Set;

import org.gradle.api.artifacts.Dependency;
import org.gradle.api.artifacts.ModuleDependency;
import org.gradle.api.artifacts.SelfResolvingDependency;
import org.gradle.api.internal.artifacts.dependencies.AbstractModuleDependency;
import org.gradle.api.tasks.TaskDependency;
import org.jetbrains.annotations.Nullable;

public class SelfBreakingDependency extends AbstractModuleDependency implements SelfResolvingDependency {
	public SelfBreakingDependency() {
		super(null);
	}

	@Override
	public Set<File> resolve() {
		throw new RuntimeException();
	}

	@Override
	public Set<File> resolve(boolean b) {
		throw new RuntimeException();
	}

	@Override
	public TaskDependency getBuildDependencies() {
		return task -> Collections.emptySet();
	}

	@Nullable
	@Override
	public String getGroup() {
		return "break";
	}

	@Override
	public String getName() {
		return "break";
	}

	@Nullable
	@Override
	public String getVersion() {
		return "break";
	}

	@Override
	public boolean contentEquals(Dependency dependency) {
		return false;
	}

	@Override
	public ModuleDependency copy() {
		return this;
	}
}
