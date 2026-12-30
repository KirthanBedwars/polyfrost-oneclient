

package net.fabricmc.loom.configuration.providers.mappings;

import java.io.File;
import java.nio.file.Path;
import java.util.function.Supplier;

import org.gradle.api.Project;
import org.gradle.api.artifacts.Configuration;
import org.gradle.api.artifacts.Dependency;
import org.gradle.api.artifacts.MinimalExternalModuleDependency;
import org.gradle.api.artifacts.ResolutionStrategy;
import org.gradle.api.logging.Logger;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.api.mappings.layered.MappingContext;
import net.fabricmc.loom.configuration.providers.minecraft.MinecraftProvider;
import net.fabricmc.loom.util.download.DownloadBuilder;
import net.fabricmc.loom.util.service.ScopedSharedServiceManager;
import net.fabricmc.mappingio.tree.MemoryMappingTree;

public class GradleMappingContext implements MappingContext {
	private final Project project;
	private final LoomGradleExtension extension;
	private final String workingDirName;

	public GradleMappingContext(Project project, String workingDirName) {
		this.project = project;
		this.extension = LoomGradleExtension.get(project);
		this.workingDirName = workingDirName;
	}

	@Override
	public Path resolveDependency(Dependency dependency) {
		Configuration configuration = project.getConfigurations().detachedConfiguration(dependency);
		// Don't allow changing versions as this breaks down with how we cache layered mappings.
		configuration.resolutionStrategy(ResolutionStrategy::failOnNonReproducibleResolution);
		return configuration.getSingleFile().toPath();
	}

	@Override
	public Path resolveMavenDependency(String mavenNotation) {
		return resolveDependency(project.getDependencies().create(mavenNotation));
	}

	@Override
	public Path resolveDependency(MinimalExternalModuleDependency dependency) {
		return resolveDependency(project.getDependencies().create(dependency));
	}

	@Override
	public Supplier<MemoryMappingTree> intermediaryTree() {
		return () -> {
			try (var serviceManager = new ScopedSharedServiceManager()) {
				return IntermediateMappingsService.getInstance(serviceManager, project, minecraftProvider()).getMemoryMappingTree();
			}
		};
	}

	@Override
	public MinecraftProvider minecraftProvider() {
		return extension.getMinecraftProvider();
	}

	@Override
	public Path workingDirectory(String name) {
		return new File(minecraftProvider().dir("layered/working_dir/" + workingDirName), name).toPath();
	}

	@Override
	public Logger getLogger() {
		return project.getLogger();
	}

	@Override
	public DownloadBuilder download(String url) {
		return extension.download(url);
	}

	@Override
	public boolean refreshDeps() {
		return extension.refreshDeps();
	}

	public Project getProject() {
		return project;
	}

	public LoomGradleExtension getExtension() {
		return extension;
	}
}
