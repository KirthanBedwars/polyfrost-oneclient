

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "org_lwjgl_openal_AL.h"
#include "extal.h"
#include "common_tools.h"

#include <dlfcn.h>

static void* handleOAL;

void *extal_NativeGetFunctionPointer(const char *function) {
	return dlsym(handleOAL, function);
}

void extal_LoadLibrary(JNIEnv *env, jstring path) {
	char *path_str = GetStringNativeChars(env, path);
	printfDebugJava(env, "Testing '%s'", path_str);
	handleOAL = dlopen(path_str, RTLD_LAZY);
	if (handleOAL != NULL) {
		printfDebugJava(env, "Found OpenAL at '%s'", path_str);
	} else {
		throwException(env, "Could not load OpenAL library");
	}
	free(path_str);
}

void extal_UnloadLibrary() {
	if (handleOAL != NULL) {
		dlclose(handleOAL);
		handleOAL = NULL;
	}
}
