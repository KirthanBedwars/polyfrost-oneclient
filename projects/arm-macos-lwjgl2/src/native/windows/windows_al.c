

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "extal.h"
#include "common_tools.h"

/**
 * $Id$
 *
 * This file contains the AL extension assigning mechanism
 *
 * @version $Revision$
 */
/* Handle to OpenAL Library */
static HMODULE handleOAL;

void *extal_NativeGetFunctionPointer(const char *function) {
	return GetProcAddress(handleOAL, function);
}

void extal_LoadLibrary(JNIEnv *env, jstring path) {
	char *path_str = GetStringNativeChars(env, path);
	printfDebugJava(env, "Testing '%s'", path_str);
	handleOAL = LoadLibrary(path_str);
	if (handleOAL != NULL) {
		printfDebugJava(env, "Found OpenAL at '%s'", path_str);
	} else {
		throwFormattedException(env, "Could not load OpenAL library (%d)", GetLastError());
	}
	free(path_str);
}

/**
 * Unloads the OpenAL Library
 */
void extal_UnloadLibrary() {
	FreeLibrary(handleOAL);
}
