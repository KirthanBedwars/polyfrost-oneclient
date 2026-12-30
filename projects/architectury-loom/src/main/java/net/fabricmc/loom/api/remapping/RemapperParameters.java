

package net.fabricmc.loom.api.remapping;

import org.jetbrains.annotations.ApiStatus;

/**
 * Marker interface for parameter objects to {@link RemapperExtension}s.
 *
 * <p>Design based off of Gradle's {@link org.gradle.workers.WorkParameters}.
 */
public interface RemapperParameters {
	final class None implements RemapperParameters {
		@ApiStatus.Internal
		public static None INSTANCE = new None();

		private None() {
		}
	}
}
