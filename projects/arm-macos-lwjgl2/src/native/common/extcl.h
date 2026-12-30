

#ifndef __EXTCL_H__
#define __EXTCL_H__

#include <jni.h>

#ifdef __APPLE__
    #include <OpenCL/cl_platform.h>
#else
    #include <CL/cl_platform.h>
#endif

#include "common_tools.h"

#ifdef __cplusplus
extern "C" {
#endif

#include "extgl_types.h"
#include "extcl_types.h"

// -----------------[ OpenGL-dependent typedefs ]-----------------
typedef GLsync              cl_GLsync;

// -----------------[ Callback function typedefs ]-----------------

#ifndef CL_CALLBACK
    #define CL_CALLBACK
#endif

typedef void (CL_CALLBACK * cl_create_context_callback)(const char *errinfo, const void *private_info, size_t cb, void *user_data);
typedef void (CL_CALLBACK * cl_mem_object_destructor_callback)(cl_mem memobj, void *user_data);
typedef void (CL_CALLBACK * cl_program_callback)(cl_program program, void *user_data);
typedef void (CL_CALLBACK * cl_event_callback)(cl_event event, cl_int event_command_exec_status, void *user_data);
typedef void (CL_CALLBACK * cl_native_kernel_func)(void *args);
typedef void (CL_CALLBACK * cl_printf_callback)(cl_context context, cl_uint printf_data_len, char *printf_data_ptr, void *user_data);

// -----------------[ Cross-platform functions ]-----------------

void* extcl_GetProcAddress(const char* function);
void extcl_InitializeClass(JNIEnv *env, jclass clazz, int num_functions, JavaMethodAndExtFunction *functions);
size_t extcl_CalculateImageSize(const size_t *region, size_t row_pitch, size_t slice_pitch);

// -----------------[ Platform dependent functions ]-----------------

void *extcl_NativeGetFunctionPointer(const char *function);
void extcl_LoadLibrary(JNIEnv *env, jstring path);
void extcl_UnloadLibrary();

#ifdef __cplusplus
}
#endif

#endif
