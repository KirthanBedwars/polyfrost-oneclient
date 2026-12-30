

#include <jni.h>
#include "common_tools.h"
#include "org_lwjgl_opengles_GLContext.h"
#include "extgl.h"

JNIEXPORT void JNICALL Java_org_lwjgl_opengles_GLContext_nLoadOpenGLLibrary(JNIEnv * env, jclass clazz) {
	extgl_Open(env);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengles_GLContext_nUnloadOpenGLLibrary(JNIEnv * env, jclass clazz) {
	extgl_Close();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengles_GLContext_resetNativeStubs(JNIEnv *env, jclass clazz, jclass gl_class) {
	//(*env)->UnregisterNatives(env, gl_class);
}
