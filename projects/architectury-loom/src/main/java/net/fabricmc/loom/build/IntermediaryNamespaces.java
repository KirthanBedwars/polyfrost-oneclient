

package net.fabricmc.loom.build;

import org.gradle.api.Project;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.api.mappings.layered.MappingsNamespace;

public final class IntermediaryNamespaces {
	/**
	 * Returns the intermediary namespace of the project.
	 */
	public static String intermediary(Project project) {
		return intermediaryNamespace(project).toString();
	}

	/**
	 * Returns the runtime intermediary namespace of the project.
	 * This is the namespace used in the compiled jar.
	 */
	public static String runtimeIntermediary(Project project) {
		return runtimeIntermediaryNamespace(project).toString();
	}

	/**
	 * Returns the intermediary namespace of the project.
	 */
	public static MappingsNamespace intermediaryNamespace(Project project) {
		LoomGradleExtension extension = LoomGradleExtension.get(project);
		return switch (extension.getPlatform().get()) {
		case FABRIC, QUILT -> MappingsNamespace.INTERMEDIARY;
		case FORGE -> MappingsNamespace.SRG;
		case NEOFORGE -> MappingsNamespace.MOJANG;
		};
	}

	/**
	 * Returns the intermediary namespace of the project.
	 */
	public static MappingsNamespace runtimeIntermediaryNamespace(Project project) {
		LoomGradleExtension extension = LoomGradleExtension.get(project);
		if (extension.isForge() && extension.getForgeProvider().usesMojangAtRuntime()) return MappingsNamespace.MOJANG;
		return intermediaryNamespace(project);
	}

	/**
	 * Potentially replaces the remapping target namespace for mixin refmaps.
	 *
	 * <p>All {@linkplain #intermediary(Project) intermediary-like namespaces} are replaced
	 * by {@code intermediary} since fabric-mixin-compile-extensions only supports intermediary.
	 * We transform the namespaces in the input mappings, e.g. {@code intermediary} -> {@code yraidemretni} and
	 * {@code srg} -> {@code intermediary}.
	 *
	 * @param project   the project
	 * @param namespace the original namespace
	 * @return the correct namespace to use
	 */
	public static String replaceMixinIntermediaryNamespace(Project project, String namespace) {
		return namespace.equals(runtimeIntermediary(project)) ? MappingsNamespace.INTERMEDIARY.toString() : namespace;
	}
}
