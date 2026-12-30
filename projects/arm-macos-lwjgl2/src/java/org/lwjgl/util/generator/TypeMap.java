

package org.lwjgl.util.generator;

/**
 *
 * The interface to the OpenAL/OpenGL specific generator behaviour
 *
 * @version $Revision$
 * $Id$
 */

import java.io.PrintWriter;
import java.lang.annotation.Annotation;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.type.TypeKind;

public interface TypeMap {
	void printCapabilitiesInit(PrintWriter writer);
	String getCapabilities();
	String getAPIUtilParam(boolean comma);
	void printErrorCheckMethod(PrintWriter writer, ExecutableElement method, String tabs);
	String getRegisterNativesFunctionName();
	TypeKind getPrimitiveTypeFromNativeType(Class<? extends Annotation> native_type);
	String getTypedefPostfix();
	String getFunctionPrefix();
	void printNativeIncludes(PrintWriter writer);
	Class<? extends Annotation> getStringElementType();
	Class<? extends Annotation> getStringArrayType();
	Class<? extends Annotation> getByteBufferArrayType();
	Class[] getValidAnnotationTypes(Class type);
	Class<? extends Annotation> getVoidType();
	String translateAnnotation(Class<? extends Annotation> annotation_type);
	Class getNativeTypeFromPrimitiveType(TypeKind kind);
	String getAutoTypeFromAnnotation(AnnotationMirror annotation);
	Class<? extends Annotation> getInverseType(Class<? extends Annotation> type);
	Signedness getSignednessFromType(Class<? extends Annotation> type);
}
