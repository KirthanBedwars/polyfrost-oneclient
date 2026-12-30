

package net.fabricmc.loom.configuration;

import org.gradle.api.Project;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.configuration.mods.ModConfigurationRemapper;
import net.fabricmc.loom.util.SourceRemapper;
import net.fabricmc.loom.util.service.SharedServiceManager;

public class LoomDependencyManager {
	public void handleDependencies(Project project, SharedServiceManager serviceManager) {
		project.getLogger().info(":setting up loom dependencies");
		LoomGradleExtension extension = LoomGradleExtension.get(project);

		SourceRemapper sourceRemapper = new SourceRemapper(project, serviceManager, true);
		String platformSuffix = extension.isForgeLike() ? "_forge" : extension.isQuilt() ? "_arch_quilt" : "";
		String mappingsIdentifier = extension.getMappingConfiguration().mappingsIdentifier() + platformSuffix;

		ModConfigurationRemapper.supplyModConfigurations(project, serviceManager, mappingsIdentifier, extension, sourceRemapper);

		sourceRemapper.remapAll();

		if (extension.getInstallerData() == null && !extension.isForgeLike()) {
			if (extension.isQuilt()) {
				project.getLogger().warn("quilt_installer.json not found in dependencies!");
			} else {
				project.getLogger().warn("fabric-installer.json not found in dependencies!");
			}
		}
	}
}
