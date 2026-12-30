
#include <stdio.h>
#include <string.h>
#include <dlfcn.h>
#include "extgl.h"

static void * lib_gl_handle = NULL;

bool extgl_Open(JNIEnv *env) {
	if ( lib_gl_handle != NULL )
		return true;

	lib_gl_handle = dlopen("libGLESv2.so", RTLD_LAZY | RTLD_GLOBAL);
	if (lib_gl_handle == NULL) {
		throwFormattedException(env, "Error loading libGLESv2.so: %s", dlerror());
		return false;
	}
	return true;
}

void extgl_Close(void) {
	dlclose(lib_gl_handle);
	lib_gl_handle = NULL;
}

void *extgl_GetProcAddress(const char *name) {
    void *t = eglGetProcAddress(name);

    if ( t == NULL ) {
		t = dlsym(lib_gl_handle, name);
		if ( t == NULL )
            printfDebug("Could not locate symbol %s\n", name);
    }

    //if ( t != NULL )
        //printfDebug("Located symbol %s\n", name);

	return t;
}