
package org.lwjgl.util.generator;

import java.nio.ByteBuffer;
import javax.lang.model.type.*;
import javax.lang.model.util.SimpleTypeVisitor6;

/**
 * A TypeVisitor that translates (annotated) TypeMirrors to java types
 * (represented by a Class)
 *
 * @version $Revision$ $Id$
 */
public class JavaTypeTranslator extends SimpleTypeVisitor6<Void, Void> {

	private Class type;

	public Class getType() {
		return type;
	}

	@Override
	public Void visitArray(ArrayType t, Void o) {
		final TypeMirror componentType = t.getComponentType();
		try {
			final Class c = Class.forName(t.getComponentType().toString());
			if ( CharSequence.class.isAssignableFrom(c) || ByteBuffer.class.isAssignableFrom(c) || org.lwjgl.PointerWrapper.class.isAssignableFrom(c) ) {
				type = Class.forName("[L" + t.getComponentType() + ";");
			}
		} catch (ClassNotFoundException ex) {
			type = null;
		} finally {
			if ( type == null ) {
				if ( componentType instanceof PrimitiveType ) {
					type = getPrimitiveArrayClassFromKind(componentType.getKind());
				} else {
					throw new RuntimeException(t + " is not allowed");
				}
			}
			return DEFAULT_VALUE;
		}
	}

	public static Class getPrimitiveClassFromKind(TypeKind kind) {
		switch ( kind ) {
			case LONG:
				return long.class;
			case INT:
				return int.class;
			case DOUBLE:
				return double.class;
			case FLOAT:
				return float.class;
			case SHORT:
				return short.class;
			case BYTE:
				return byte.class;
			case BOOLEAN:
				return boolean.class;
			default:
				throw new RuntimeException(kind + " is not allowed");
		}
	}

	private static Class getPrimitiveArrayClassFromKind(TypeKind kind) {
		switch ( kind ) {
			case LONG:
				return long[].class;
			case INT:
				return int[].class;
			case DOUBLE:
				return double[].class;
			case FLOAT:
				return float[].class;
			case SHORT:
				return short[].class;
			case BYTE:
				return byte[].class;
			case BOOLEAN:
				return boolean[].class;
			default:
				throw new RuntimeException(kind + " is not allowed");
		}
	}

	@Override
	public Void visitPrimitive(PrimitiveType t, Void p) {
		type = getPrimitiveClassFromKind(t.getKind());
		return DEFAULT_VALUE;
	}

	@Override
	public Void visitDeclared(DeclaredType t, Void o) {
		if ( t.asElement().getKind().isClass() ) {
			visitClassType(t);
		} else if ( t.asElement().getKind().isInterface() ) {
			visitInterfaceType(t);
		} else {
			throw new RuntimeException(t.asElement().getKind() + " is not allowed");
		}
		return DEFAULT_VALUE;
	}

	private void visitClassType(DeclaredType t) {
		type = NativeTypeTranslator.getClassFromType(t);
	}

	private void visitInterfaceType(DeclaredType t) {
		type = NativeTypeTranslator.getClassFromType(t);
	}

	@Override
	public Void visitNoType(NoType t, Void p) {
		type = void.class;
		return DEFAULT_VALUE;
	}

}
