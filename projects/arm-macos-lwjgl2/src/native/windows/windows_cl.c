

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <windows.h>
#include "extcl.h"
#include "common_tools.h"

/**
 * This file contains the CL extension assigning mechanism
 *
 */
 
/* Handle to OpenCL Library */
static HMODULE handleOCL;

void * extcl_NativeGetFunctionPointer(const char *func_name) {
    return GetProcAddress(handleOCL, func_name);
}

void extcl_LoadLibrary(JNIEnv *env, jstring path) {
	char *path_str = GetStringNativeChars(env, path);
	printfDebugJava(env, "Testing '%s'", path_str);
	handleOCL = LoadLibrary(path_str);
	if (handleOCL != NULL) {
		printfDebugJava(env, "Found OpenCL at '%s'", path_str);
	} else {
		throwFormattedException(env, "Could not load OpenCL library (%d)", GetLastError());
	}
	free(path_str);
}

/**
 * Unloads the OpenCL Library
 */
void extcl_UnloadLibrary() {
    if ( handleOCL != NULL ) {
	    FreeLibrary(handleOCL);
	    handleOCL = NULL;
	}
}