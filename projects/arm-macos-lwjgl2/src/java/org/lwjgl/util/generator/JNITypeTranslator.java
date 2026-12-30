

package org.lwjgl.util.generator;

import org.lwjgl.PointerBuffer;

import java.nio.Buffer;
import javax.lang.model.type.ArrayType;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.NoType;
import javax.lang.model.type.PrimitiveType;
import javax.lang.model.util.SimpleTypeVisitor6;

/**
 * A TypeVisitor that translates TypeMirrors to JNI
 * type strings.
 *
 * @version $Revision$
 *          $Id$
 */
public class JNITypeTranslator extends SimpleTypeVisitor6<Void, Void> {

	private final StringBuilder signature = new StringBuilder();

	private boolean objectReturn;

	public String getSignature() {
		return signature.toString();
	}

	public String getReturnSignature() {
		return objectReturn ? "jobject" : signature.toString();
	}

	@Override
	public Void visitArray(ArrayType t, Void o) {
		final String className = t.getComponentType().toString();
		if ( "java.lang.CharSequence".equals(className) )
			signature.append("jlong");
		else if ( "java.nio.ByteBuffer".equals(className) )
			signature.append("jobjectArray");
		else if ( "org.lwjgl.opencl.CLMem".equals(className) )
			signature.append("jobjectArray");
		else
			throw new RuntimeException(t + " is not allowed");
		return DEFAULT_VALUE;
	}

	private void visitClassType(DeclaredType t) {
		final Class<?> type = Utils.getJavaType(t);
		if ( Buffer.class.isAssignableFrom(type) || PointerBuffer.class.isAssignableFrom(type) ) {
			signature.append("jlong");
			objectReturn = true;
		} else
			signature.append("jobject");
	}

	@Override
	public Void visitDeclared(DeclaredType t, Void o) {
		if ( t.asElement().getKind().isClass() )
			visitClassType(t);
		return DEFAULT_VALUE;
	}

	@Override
	public Void visitPrimitive(PrimitiveType t, Void o) {
		String type;
		switch ( t.getKind() ) {
			case LONG:
				type = "jlong";
				break;
			case INT:
				type = "jint";
				break;
			case FLOAT:
				type = "jfloat";
				break;
			case SHORT:
				type = "jshort";
				break;
			case BYTE:
				type = "jbyte";
				break;
			case DOUBLE:
				type = "jdouble";
				break;
			case BOOLEAN:
				type = "jboolean";
				break;
			default:
				throw new RuntimeException(t + " is not allowed");
		}
		signature.append(type);
		return DEFAULT_VALUE;
	}

	@Override
	public Void visitNoType(NoType t, Void o) {
		signature.append(t.toString());
		return DEFAULT_VALUE;
	}

}
