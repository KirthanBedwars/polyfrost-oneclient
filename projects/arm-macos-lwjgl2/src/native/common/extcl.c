

#include <jni.h>
#include "extcl.h"

typedef CL_API_ENTRY void * (CL_API_CALL *clGetExtensionFunctionAddressPROC) (const char * func_name);
static clGetExtensionFunctionAddressPROC clGetExtensionFunctionAddress;

/**
 * Retrieves a pointer to the named function
 *
 * @param function Name of function
 * @return pointer to named function, or NULL if not found
 */
void* extcl_GetProcAddress(const char * function) {
    void *p = NULL;

    if ( clGetExtensionFunctionAddress == NULL )
        clGetExtensionFunctionAddress = extcl_NativeGetFunctionPointer("clGetExtensionFunctionAddress");

    p = clGetExtensionFunctionAddress(function);
    if ( p == NULL )
	    p = extcl_NativeGetFunctionPointer(function);

	return p;
}

void extcl_InitializeClass(JNIEnv *env, jclass clazz, int num_functions, JavaMethodAndExtFunction *functions) {
	ext_InitializeClass(env, clazz, &extcl_GetProcAddress, num_functions, functions);
}

size_t extcl_CalculateImageSize(const size_t *region, size_t row_pitch, size_t slice_pitch) {
    if ( slice_pitch == 0 )
        return region[1] * row_pitch;
    else
        return region[2] * slice_pitch;
}
