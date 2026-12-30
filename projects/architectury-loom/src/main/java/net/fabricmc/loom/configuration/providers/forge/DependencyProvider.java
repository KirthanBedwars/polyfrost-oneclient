

package net.fabricmc.loom.configuration.providers.forge;

import java.io.File;
import java.nio.file.Path;

import org.gradle.api.Project;
import org.gradle.api.artifacts.Dependency;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.configuration.DependencyInfo;
import net.fabricmc.loom.configuration.providers.minecraft.MinecraftProvider;
import net.fabricmc.loom.extension.LoomFiles;

public abstract class DependencyProvider {
	private final Project project;
	private final LoomGradleExtension extension;

	public DependencyProvider(Project project) {
		this.project = project;
		this.extension = LoomGradleExtension.get(project);
	}

	public abstract void provide(DependencyInfo dependency) throws Exception;

	public abstract String getTargetConfig();

	public Dependency addDependency(Object object, String target) {
		return addDependency(project, object, target);
	}

	static Dependency addDependency(Project project, Object object, String target) {
		if (object instanceof File || object instanceof Path) {
			object = project.files(object);
		}

		return project.getDependencies().add(target, object);
	}

	public Project getProject() {
		return project;
	}

	public LoomGradleExtension getExtension() {
		return extension;
	}

	public LoomFiles getDirectories() {
		return getExtension().getFiles();
	}

	public MinecraftProvider getMinecraftProvider() {
		return getExtension().getMinecraftProvider();
	}

	public boolean refreshDeps() {
		return getExtension().refreshDeps();
	}
}
