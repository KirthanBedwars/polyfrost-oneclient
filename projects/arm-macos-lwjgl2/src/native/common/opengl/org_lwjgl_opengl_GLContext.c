

#include <jni.h>
#include "common_tools.h"
#include "org_lwjgl_opengl_GLContext.h"
#include "extgl.h"

JNIEXPORT jlong JNICALL Java_org_lwjgl_opengl_GLContext_ngetFunctionAddress(JNIEnv *env, jclass clazz, jlong function_name) {
	return (jlong)(intptr_t)extgl_GetProcAddress((char *)(intptr_t)function_name);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GLContext_nLoadOpenGLLibrary(JNIEnv * env, jclass clazz) {
	extgl_Open(env);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GLContext_nUnloadOpenGLLibrary(JNIEnv * env, jclass clazz) {
	extgl_Close();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GLContext_resetNativeStubs(JNIEnv *env, jclass clazz, jclass gl_class) {
	(*env)->UnregisterNatives(env, gl_class);
}
