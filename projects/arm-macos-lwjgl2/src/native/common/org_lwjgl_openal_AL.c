

#include <jni.h>
#include "org_lwjgl_openal_AL.h"
#include "extal.h"

JNIEXPORT void JNICALL Java_org_lwjgl_openal_AL_nCreate(JNIEnv *env, jclass clazz, jstring oalPath) {
	extal_LoadLibrary(env, oalPath);
}

JNIEXPORT void JNICALL Java_org_lwjgl_openal_AL_nDestroy(JNIEnv *env, jclass clazz) {
	extal_UnloadLibrary();
}

JNIEXPORT void JNICALL Java_org_lwjgl_openal_AL_resetNativeStubs(JNIEnv *env, jclass clazz, jclass al_class) {
	(*env)->UnregisterNatives(env, al_class);
}
