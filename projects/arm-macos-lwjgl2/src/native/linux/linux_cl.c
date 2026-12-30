

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "extcl.h"
#include "common_tools.h"

#include <dlfcn.h>

static void* handleOCL;

void *extcl_NativeGetFunctionPointer(const char *function) {
	return dlsym(handleOCL, function);
}

void extcl_LoadLibrary(JNIEnv *env, jstring path) {
	char *path_str = GetStringNativeChars(env, path);
	printfDebugJava(env, "Testing '%s'", path_str);
	handleOCL = dlopen(path_str, RTLD_LAZY);
	if (handleOCL != NULL) {
		printfDebugJava(env, "Found OpenCL at '%s'", path_str);
	} else {
		throwException(env, "Could not load OpenCL library");
	}
	free(path_str);
}

void extcl_UnloadLibrary() {
	if (handleOCL != NULL) {
		dlclose(handleOCL);
		handleOCL = NULL;
	}
}
