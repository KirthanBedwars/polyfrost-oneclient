

package net.fabricmc.loom.test.integration.buildSrc.remapext

import org.objectweb.asm.ClassVisitor
import org.objectweb.asm.MethodVisitor

class StringReplacementClassVisitor extends ClassVisitor {
	final Map<String, String> replacements

	StringReplacementClassVisitor(int api, ClassVisitor classVisitor, Map<String, String> replacements) {
		super(api, classVisitor)
		this.replacements = replacements
	}

	@Override
	MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
		def methodVisitor = super.visitMethod(access, name, descriptor, signature, exceptions)
		return new StringReplacementMethodVisitor(api, methodVisitor)
	}

	class StringReplacementMethodVisitor extends MethodVisitor {
		StringReplacementMethodVisitor(int api, MethodVisitor methodVisitor) {
			super(api, methodVisitor)
		}

		@Override
		void visitLdcInsn(Object value) {
			if (value instanceof String) {
				String replacement = replacements.get(value)
				if (replacement != null) {
					value = replacement
				}
			}

			super.visitLdcInsn(value)
		}
	}
}
