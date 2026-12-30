

package net.fabricmc.loom.api.remapping;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import net.fabricmc.tinyremapper.TinyRemapper;

/**
 * A remapper extension, that has direct access to the TinyRemapper APIs.
 *
 * <p>This API is not stable and may change without notice.
 */
@ApiStatus.Experimental
public interface TinyRemapperExtension {
	/**
	 * See: {@link TinyRemapper.Builder#extraAnalyzeVisitor(TinyRemapper.AnalyzeVisitorProvider)}.
	 *
	 * @return A {@link TinyRemapper.AnalyzeVisitorProvider} or {@code null}.
	 */
	@Nullable
	default TinyRemapper.AnalyzeVisitorProvider getAnalyzeVisitorProvider(Context context) {
		return getAnalyzeVisitorProvider();
	}

	/**
	 * See: {@link TinyRemapper.Builder#extraPreApplyVisitor(TinyRemapper.ApplyVisitorProvider)}.
	 *
	 * @return A {@link TinyRemapper.ApplyVisitorProvider} or {@code null}.
	 */
	@Nullable
	default TinyRemapper.ApplyVisitorProvider getPreApplyVisitor(Context context) {
		return getPreApplyVisitor();
	}

	/**
	 * See: {@link TinyRemapper.Builder#extraPostApplyVisitor(TinyRemapper.ApplyVisitorProvider)}.
	 *
	 * @return A {@link TinyRemapper.ApplyVisitorProvider} or {@code null}.
	 */
	@Nullable
	default TinyRemapper.ApplyVisitorProvider getPostApplyVisitor(Context context) {
		return getPostApplyVisitor();
	}

	interface Context {
		/**
		 * @return The source namespace.
		 */
		String sourceNamespace();

		/**
		 * @return The target namespace.
		 */
		String targetNamespace();
	}

	// Deprecated, for removal in Loom 1.6:

	/**
	 * @deprecated Use {@link #getAnalyzeVisitorProvider(Context)} instead.
	 */
	@Deprecated(forRemoval = true)
	@Nullable
	default TinyRemapper.AnalyzeVisitorProvider getAnalyzeVisitorProvider() {
		return null;
	}

	/**
	 * @deprecated Use {@link #getPreApplyVisitor(Context)} instead.
	 */
	@Deprecated(forRemoval = true)
	@Nullable
	default TinyRemapper.ApplyVisitorProvider getPreApplyVisitor() {
		return null;
	}

	/**
	 * @deprecated Use {@link #getPostApplyVisitor(Context)} instead.
	 */
	@Deprecated(forRemoval = true)
	@Nullable
	default TinyRemapper.ApplyVisitorProvider getPostApplyVisitor() {
		return null;
	}
}
