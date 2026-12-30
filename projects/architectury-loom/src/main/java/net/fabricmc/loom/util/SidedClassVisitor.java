

package net.fabricmc.loom.util;

import java.util.Locale;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.ClassVisitor;

import net.fabricmc.tinyremapper.TinyRemapper;

/**
 * Applies the @Environment annotation to all classes.
 */
public final class SidedClassVisitor extends ClassVisitor {
	public static final TinyRemapper.ApplyVisitorProvider CLIENT = (cls, next) -> new SidedClassVisitor("client", next);
	public static final TinyRemapper.ApplyVisitorProvider SERVER = (cls, next) -> new SidedClassVisitor("server", next);

	private static final String ENVIRONMENT_DESCRIPTOR = "Lnet/fabricmc/api/Environment;";
	private static final String SIDE_DESCRIPTOR = "Lnet/fabricmc/api/EnvType;";

	private final String side;
	private boolean hasExisting = false;

	private SidedClassVisitor(String side, ClassVisitor next) {
		super(Constants.ASM_VERSION, next);
		this.side = side;
	}

	@Override
	public AnnotationVisitor visitAnnotation(String descriptor, boolean visible) {
		if (ENVIRONMENT_DESCRIPTOR.equals(descriptor)) {
			hasExisting = true;
		}

		return super.visitAnnotation(descriptor, visible);
	}

	@Override
	public void visitEnd() {
		if (!hasExisting) {
			final AnnotationVisitor annotationVisitor = visitAnnotation(ENVIRONMENT_DESCRIPTOR, true);
			annotationVisitor.visitEnum("value", SIDE_DESCRIPTOR, side.toUpperCase(Locale.ROOT));
			annotationVisitor.visitEnd();
		}

		super.visitEnd();
	}
}
