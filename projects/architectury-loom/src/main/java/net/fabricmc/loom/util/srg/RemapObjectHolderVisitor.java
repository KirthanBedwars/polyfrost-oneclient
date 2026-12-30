

package net.fabricmc.loom.util.srg;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;

import net.fabricmc.loom.util.Constants;
import net.fabricmc.loom.util.FileSystemUtil;
import net.fabricmc.mappingio.tree.MappingTree;

public class RemapObjectHolderVisitor extends ClassVisitor {
	private final MappingTree mappings;
	private final int from;
	private final int to;

	public RemapObjectHolderVisitor(int api, ClassVisitor classVisitor, MappingTree mappings, String from, String to) {
		super(api, classVisitor);
		this.mappings = mappings;
		this.from = this.mappings.getNamespaceId(from);
		this.to = this.mappings.getNamespaceId(to);
	}

	public static void remapObjectHolder(Path jar, String className, MappingTree mappings, String from, String to) throws IOException {
		try (FileSystemUtil.Delegate fs = FileSystemUtil.getJarFileSystem(jar, false)) {
			Path classPath = fs.get().getPath(className.replace('.', '/') + ".class");

			if (Files.exists(classPath)) {
				ClassReader reader = new ClassReader(Files.readAllBytes(classPath));
				ClassWriter writer = new ClassWriter(0);
				ClassVisitor classVisitor = new RemapObjectHolderVisitor(Constants.ASM_VERSION, writer, mappings, from, to);
				reader.accept(classVisitor, 0);
				Files.write(classPath, writer.toByteArray(), StandardOpenOption.TRUNCATE_EXISTING);
			}
		}
	}

	@Override
	public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
		MethodVisitor methodVisitor = super.visitMethod(access, name, descriptor, signature, exceptions);

		if ("<clinit>".equals(name) && "()V".equals(descriptor) && from != MappingTree.NULL_NAMESPACE_ID && to != MappingTree.NULL_NAMESPACE_ID) {
			return new MethodVisitor(api, methodVisitor) {
				@Override
				public void visitLdcInsn(Object value) {
					if (value instanceof String str && str.startsWith("net.minecraft.")) {
						value = mappings.mapClassName(str.replace('.', '/'), from, to)
								.replace('/', '.');
					}

					super.visitLdcInsn(value);
				}
			};
		}

		return methodVisitor;
	}
}
