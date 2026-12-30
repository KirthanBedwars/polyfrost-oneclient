

package net.fabricmc.loom.util;

import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

public class SnowmanClassVisitor extends ClassVisitor {
	public static class SnowmanMethodVisitor extends MethodVisitor {
		public SnowmanMethodVisitor(int api, MethodVisitor methodVisitor) {
			super(api, methodVisitor);
		}

		@Override
		public void visitParameter(final String name, final int access) {
			if (name != null && name.startsWith("\u2603")) {
				super.visitParameter(null, access);
			} else {
				super.visitParameter(name, access);
			}
		}

		@Override
		public void visitLocalVariable(
				final String name,
				final String descriptor,
				final String signature,
				final Label start,
				final Label end,
				final int index) {
			String newName = name;

			if (name != null && name.startsWith("\u2603")) {
				newName = "lvt" + index;
			}

			super.visitLocalVariable(newName, descriptor, signature, start, end, index);
		}
	}

	public SnowmanClassVisitor(int api, ClassVisitor cv) {
		super(api, cv);
	}

	@Override
	public void visitSource(final String source, final String debug) {
		// Don't trust the obfuscation on this.
		super.visitSource(null, null);
	}

	@Override
	public MethodVisitor visitMethod(
			final int access,
			final String name,
			final String descriptor,
			final String signature,
			final String[] exceptions) {
		return new SnowmanMethodVisitor(api, super.visitMethod(access, name, descriptor, signature, exceptions));
	}
}
