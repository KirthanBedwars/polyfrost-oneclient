

package net.fabricmc.loom.configuration.providers.minecraft.library.processors;

import java.util.function.Consumer;
import java.util.function.Predicate;

import org.gradle.api.artifacts.dsl.RepositoryHandler;

import net.fabricmc.loom.LoomRepositoryPlugin;
import net.fabricmc.loom.configuration.providers.minecraft.library.Library;
import net.fabricmc.loom.configuration.providers.minecraft.library.LibraryContext;
import net.fabricmc.loom.configuration.providers.minecraft.library.LibraryProcessor;
import net.fabricmc.loom.util.Platform;

public class LWJGL3UpgradeLibraryProcessor extends LibraryProcessor {
	private static final String LWJGL_GROUP = "org.lwjgl";
	private static final String LWJGL_VERSION = "3.3.2";

	public LWJGL3UpgradeLibraryProcessor(Platform platform, LibraryContext context) {
		super(platform, context);
	}

	@Override
	public ApplicationResult getApplicationResult() {
		if (!context.usesLWJGL3()) {
			// Only supports LWJGL 3
			return ApplicationResult.DONT_APPLY;
		}

		if (context.isJava19OrLater() && !context.supportsJava19OrLater()) {
			// Update LWJGL when Java 19 is not supported
			return ApplicationResult.MUST_APPLY;
		}

		if (upgradeMacOSArm()) {
			// Update LWJGL when ARM64 macOS is not supported
			return ApplicationResult.MUST_APPLY;
		}

		// If the developer requests we can still upgrade LWJGL on this platform
		return ApplicationResult.CAN_APPLY;
	}

	@Override
	public Predicate<Library> apply(Consumer<Library> dependencyConsumer) {
		return library -> {
			if (library.is(LWJGL_GROUP) && library.name().startsWith("lwjgl")) {
				// Replace the natives with the new version, none natives become runtime only
				final Library.Target target = library.target() == Library.Target.NATIVES ? Library.Target.NATIVES : Library.Target.RUNTIME;
				final Library upgradedLibrary = library.withVersion(LWJGL_VERSION).withTarget(target);
				dependencyConsumer.accept(upgradedLibrary);
			}

			return true;
		};
	}

	@Override
	public void applyRepositories(RepositoryHandler repositories) {
		LoomRepositoryPlugin.forceLWJGLFromMavenCentral(repositories);
	}

	// Add support for macOS
	private boolean upgradeMacOSArm() {
		return platform.getOperatingSystem().isMacOS() && platform.getArchitecture().isArm() && !context.supportsArm64(Platform.OperatingSystem.MAC_OS) && !context.hasClasspathNatives();
	}
}
