

package net.fabricmc.loom.configuration;

import org.gradle.api.Project;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.util.service.SharedServiceManager;

public interface ConfigContext {
	Project project();
	SharedServiceManager serviceManager();
	LoomGradleExtension extension();
}
