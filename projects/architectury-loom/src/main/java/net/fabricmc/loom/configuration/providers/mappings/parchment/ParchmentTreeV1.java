

package net.fabricmc.loom.configuration.providers.mappings.parchment;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.mappingio.MappedElementKind;
import net.fabricmc.mappingio.MappingVisitor;

public record ParchmentTreeV1(
		String version,
		@Nullable
		List<Class> classes,
		@Nullable
		List<Package> packages
) {
	public void visit(MappingVisitor visitor, String srcNamespace) throws IOException {
		while (true) {
			if (visitor.visitHeader()) {
				visitor.visitNamespaces(srcNamespace, Collections.emptyList());
			}

			if (visitor.visitContent()) {
				if (classes() != null) {
					for (Class c : classes()) {
						c.visit(visitor);
					}
				}
			}

			if (visitor.visitEnd()) {
				break;
			}
		}
	}

	public record Class(
			String name,
			@Nullable
			List<Field> fields,
			@Nullable
			List<Method> methods,
			@Nullable
			List<String> javadoc
	) {
		public void visit(MappingVisitor visitor) throws IOException {
			if (visitor.visitClass(name())) {
				if (!visitor.visitElementContent(MappedElementKind.CLASS)) {
					return;
				}

				if (fields() != null) {
					for (Field field : fields()) {
						field.visit(visitor);
					}
				}

				if (methods() != null) {
					for (Method method : methods()) {
						method.visit(visitor);
					}
				}

				if (javadoc() != null) {
					visitor.visitComment(MappedElementKind.CLASS, String.join("\n", javadoc()));
				}
			}
		}
	}

	public record Field(
			String name,
			String descriptor,
			@Nullable
			List<String> javadoc
	) {
		public void visit(MappingVisitor visitor) throws IOException {
			if (visitor.visitField(name, descriptor)) {
				if (!visitor.visitElementContent(MappedElementKind.FIELD)) {
					return;
				}

				if (javadoc() != null) {
					visitor.visitComment(MappedElementKind.FIELD, String.join("\n", javadoc()));
				}
			}
		}
	}

	public record Method(
			String name,
			String descriptor,
			@Nullable
			List<Parameter> parameters,
			@Nullable
			List<String> javadoc
	) {
		public void visit(MappingVisitor visitor) throws IOException {
			if (visitor.visitMethod(name, descriptor)) {
				if (!visitor.visitElementContent(MappedElementKind.METHOD)) {
					return;
				}

				if (parameters() != null) {
					for (Parameter parameter : parameters()) {
						parameter.visit(visitor);
					}
				}

				if (javadoc() != null) {
					visitor.visitComment(MappedElementKind.METHOD, String.join("\n", javadoc()));
				}
			}
		}
	}

	public record Parameter(
			int index,
			String name,
			@Nullable
			String javadoc
	) {
		public void visit(MappingVisitor visitor) throws IOException {
			if (visitor.visitMethodArg(index, index, name)) {
				if (!visitor.visitElementContent(MappedElementKind.METHOD_ARG)) {
					return;
				}

				if (javadoc() != null) {
					visitor.visitComment(MappedElementKind.METHOD_ARG, javadoc);
				}
			}
		}
	}

	public record Package(
			String name,
			List<String> javadoc
	) { }
}
