

package net.fabricmc.loom.api.mappings.layered;

import java.nio.file.Path;
import java.util.function.Supplier;

import org.gradle.api.artifacts.Dependency;
import org.gradle.api.artifacts.MinimalExternalModuleDependency;
import org.gradle.api.logging.Logger;
import org.jetbrains.annotations.ApiStatus;

import net.fabricmc.loom.configuration.providers.minecraft.MinecraftProvider;
import net.fabricmc.loom.util.download.DownloadBuilder;
import net.fabricmc.mappingio.tree.MemoryMappingTree;

@ApiStatus.Experimental /* Very Experimental and not cleanly separated from the impl atm */
public interface MappingContext {
	Path resolveDependency(Dependency dependency);

	Path resolveDependency(MinimalExternalModuleDependency dependency);

	Path resolveMavenDependency(String mavenNotation);

	Supplier<MemoryMappingTree> intermediaryTree();

	MinecraftProvider minecraftProvider();

	default String minecraftVersion() {
		return minecraftProvider().minecraftVersion();
	}

	/**
	 * Creates a temporary working dir to be used to store working files.
	 */
	Path workingDirectory(String name);

	Logger getLogger();

	DownloadBuilder download(String url);

	boolean refreshDeps();
}
