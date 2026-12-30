

package net.fabricmc.loom.extension;

import javax.inject.Inject;

import org.gradle.api.Project;
import org.gradle.api.file.ConfigurableFileCollection;

import net.fabricmc.loom.api.NeoForgeExtensionAPI;

public class NeoForgeExtensionImpl implements NeoForgeExtensionAPI {
	private final ConfigurableFileCollection accessTransformers;

	@Inject
	public NeoForgeExtensionImpl(Project project) {
		accessTransformers = project.getObjects().fileCollection();
	}

	@Override
	public ConfigurableFileCollection getAccessTransformers() {
		return accessTransformers;
	}

	@Override
	public void accessTransformer(Object file) {
		accessTransformers.from(file);
	}
}
