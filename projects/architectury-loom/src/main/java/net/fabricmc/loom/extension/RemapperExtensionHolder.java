

package net.fabricmc.loom.extension;

import javax.inject.Inject;

import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Nested;
import org.gradle.api.tasks.Optional;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.commons.Remapper;

import net.fabricmc.loom.api.remapping.RemapperContext;
import net.fabricmc.loom.api.remapping.RemapperExtension;
import net.fabricmc.loom.api.remapping.RemapperParameters;
import net.fabricmc.loom.api.remapping.TinyRemapperExtension;
import net.fabricmc.tinyremapper.TinyRemapper;
import net.fabricmc.tinyremapper.api.TrClass;

public abstract class RemapperExtensionHolder {
	// Null when RemapperParameters.None.class
	private final RemapperParameters remapperParameters;

	@Inject
	public RemapperExtensionHolder(RemapperParameters remapperParameters) {
		this.remapperParameters = remapperParameters;
	}

	@Input
	public abstract Property<Class<? extends RemapperExtension<?>>> getRemapperExtensionClass();

	@Nested
	@Optional
	public RemapperParameters getRemapperParameters() {
		return remapperParameters;
	}

	public void apply(TinyRemapper.Builder tinyRemapperBuilder, String sourceNamespace, String targetNamespace, ObjectFactory objectFactory) {
		final RemapperExtension<?> remapperExtension = newInstance(objectFactory);

		tinyRemapperBuilder.extraPostApplyVisitor(new RemapperExtensionImpl(remapperExtension, sourceNamespace, targetNamespace));

		if (remapperExtension instanceof TinyRemapperExtension tinyRemapperExtension) {
			final var context = new TinyRemapperContextImpl(sourceNamespace, targetNamespace);

			final TinyRemapper.AnalyzeVisitorProvider analyzeVisitorProvider = tinyRemapperExtension.getAnalyzeVisitorProvider(context);
			final TinyRemapper.ApplyVisitorProvider preApplyVisitorProvider = tinyRemapperExtension.getPreApplyVisitor(context);
			final TinyRemapper.ApplyVisitorProvider postApplyVisitorProvider = tinyRemapperExtension.getPostApplyVisitor(context);

			if (analyzeVisitorProvider != null) {
				tinyRemapperBuilder.extraAnalyzeVisitor(analyzeVisitorProvider);
			}

			if (preApplyVisitorProvider != null) {
				tinyRemapperBuilder.extraPreApplyVisitor(preApplyVisitorProvider);
			}

			if (postApplyVisitorProvider != null) {
				tinyRemapperBuilder.extraPostApplyVisitor(postApplyVisitorProvider);
			}
		}
	}

	private RemapperExtension<?> newInstance(ObjectFactory objectFactory) {
		try {
			Class<? extends RemapperExtension<?>> remapperExtensionClass = getRemapperExtensionClass().get();

			if (remapperParameters == RemapperParameters.None.INSTANCE) {
				return objectFactory.newInstance(remapperExtensionClass);
			}

			return objectFactory.newInstance(remapperExtensionClass, remapperParameters);
		} catch (Exception e) {
			throw new RuntimeException("Failed to create remapper extension", e);
		}
	}

	private static final class RemapperExtensionImpl implements TinyRemapper.ApplyVisitorProvider {
		private final RemapperExtension<?> remapperExtension;
		private final String sourceNamespace;
		private final String targetNamespace;

		@Nullable
		private RemapperContext context;

		private RemapperExtensionImpl(RemapperExtension<?> remapperExtension, String sourceNamespace, String targetNamespace) {
			this.remapperExtension = remapperExtension;
			this.sourceNamespace = sourceNamespace;
			this.targetNamespace = targetNamespace;
		}

		@Override
		public ClassVisitor insertApplyVisitor(TrClass cls, ClassVisitor next) {
			if (context == null) {
				context = new RemapperContextImpl(cls.getEnvironment().getRemapper(), sourceNamespace, targetNamespace);
			}

			return remapperExtension.insertVisitor(cls.getName(), context, next);
		}
	}

	private record RemapperContextImpl(Remapper remapper, String sourceNamespace, String targetNamespace) implements RemapperContext {
	}

	private record TinyRemapperContextImpl(String sourceNamespace, String targetNamespace) implements TinyRemapperExtension.Context {
	}
}
