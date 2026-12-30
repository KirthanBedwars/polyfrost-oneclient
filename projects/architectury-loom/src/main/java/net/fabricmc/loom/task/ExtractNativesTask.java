

package net.fabricmc.loom.task;

import java.io.File;

import javax.inject.Inject;

import org.gradle.api.tasks.Sync;

import net.fabricmc.loom.LoomGradleExtension;
import net.fabricmc.loom.util.Constants;

public abstract class ExtractNativesTask extends Sync {
	@Inject
	public ExtractNativesTask() {
		// Is there a lazy way to do this for many files? - Doesnt seem there is...
		for (File nativeFile : getProject().getConfigurations().getByName(Constants.Configurations.MINECRAFT_NATIVES).getFiles()) {
			from(getProject().zipTree(nativeFile), copySpec -> {
				copySpec.exclude("META-INF/**");
				// Fix pre LWJGL 3 versions on Macos. See: https://github.com/FabricMC/fabric-loom/issues/955
				copySpec.rename(s -> s.replace(".jnilib", ".dylib"));
			});
		}

		into(LoomGradleExtension.get(getProject()).getFiles().getNativesDirectory(getProject()));

		setDescription("Downloads and extracts the minecraft natives");
	}
}
