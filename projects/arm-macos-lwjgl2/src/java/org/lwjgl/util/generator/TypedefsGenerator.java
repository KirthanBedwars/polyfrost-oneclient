

package org.lwjgl.util.generator;

/**
 *
 * A TypeVisitor that generates the native typedefs.
 *
 * @version $Revision$
 * $Id$
 */

import java.io.PrintWriter;
import java.util.Collection;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;

public class TypedefsGenerator {
	private static void generateNativeTypedefs(TypeMap type_map, PrintWriter writer, ExecutableElement method) {
		TypeMirror return_type = method.getReturnType();
		writer.print("typedef ");
		writer.print(type_map.getTypedefPostfix());
		NativeTypeTranslator translator = new NativeTypeTranslator(type_map, method);
		return_type.accept(translator, null);
		writer.print(translator.getSignature());
		writer.print(" (");
		writer.print(type_map.getFunctionPrefix());
		writer.print(" *" + Utils.getTypedefName(method) + ") (");
		generateNativeTypedefsParameters(type_map, writer, method.getParameters());
		writer.println(");");
	}

	private static void generateNativeTypedefsParameters(TypeMap type_map, PrintWriter writer, Collection<? extends VariableElement> params) {
		if ( params.size() > 0 ) {
			boolean first = true;
			for ( VariableElement param : params ) {
				if ( param.getAnnotation(Helper.class) != null )
					continue;

				if ( first )
					first = false;
				else
					writer.print(", ");

				generateNativeTypedefsParameter(type_map, writer, param);
			}
		}
	}

	private static void generateNativeTypedefsParameter(TypeMap type_map, PrintWriter writer, VariableElement param) {
		NativeTypeTranslator translator = new NativeTypeTranslator(type_map, param);
		param.asType().accept(translator, null);
		writer.print(translator.getSignature());
		if ( param.getAnnotation(Result.class) != null || param.getAnnotation(Indirect.class) != null || param.getAnnotation(PointerArray.class) != null )
			writer.print("*");
		writer.print(" " + param.getSimpleName());
	}

	public static void generateNativeTypedefs(TypeMap type_map, PrintWriter writer, Collection<? extends ExecutableElement> methods) {
		for ( ExecutableElement method : methods ) {
			if ( method.getAnnotation(Alternate.class) == null && method.getAnnotation(Reuse.class) == null )
				generateNativeTypedefs(type_map, writer, method);
		}
	}

}
