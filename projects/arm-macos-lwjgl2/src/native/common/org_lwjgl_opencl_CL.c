

#include <jni.h>
#include "org_lwjgl_opencl_CL.h"
#include "extcl.h"

JNIEXPORT void JNICALL Java_org_lwjgl_opencl_CL_nCreate(JNIEnv *env, jclass clazz, jstring oclPath) {
	extcl_LoadLibrary(env, oclPath);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opencl_CL_nDestroy(JNIEnv *env, jclass clazz) {
	extcl_UnloadLibrary();
}

JNIEXPORT jlong JNICALL Java_org_lwjgl_opencl_CL_ngetFunctionAddress(JNIEnv *env, jclass clazz, jlong function_name) {
	return (jlong)(intptr_t)extcl_GetProcAddress((char *)(intptr_t)function_name);
}

JNIEXPORT jobject JNICALL Java_org_lwjgl_opencl_CL_getHostBuffer(JNIEnv *env, jclass clazz, jlong address, jint size) {
    return safeNewBuffer(env, (void *)(intptr_t)address, size);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opencl_CL_resetNativeStubs(JNIEnv *env, jclass clazz, jclass cl_class) {
	(*env)->UnregisterNatives(env, cl_class);
}
