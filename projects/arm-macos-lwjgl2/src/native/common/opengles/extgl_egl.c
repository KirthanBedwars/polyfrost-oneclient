
#include "extgl_egl.h"

static void extgl_InitEGLKHRLockSurface(EGLExtensions *extensions) {
	ExtFunction functions[] = {
		{ "eglLockSurfaceKHR", (void *)&extensions->eglLockSurfaceKHR },
		{ "eglUnlockSurfaceKHR", (void *)&extensions->eglUnlockSurfaceKHR }
	};
	if ( extensions->EGLKHRLockSurface )
		extensions->EGLKHRLockSurface = extgl_InitializeFunctions(sizeof(functions)/sizeof(ExtFunction), functions);
}

static void extgl_InitEGLKHRImageBase(EGLExtensions *extensions) {
	ExtFunction functions[] = {
		{ "eglCreateImageKHR", (void *)&extensions->eglCreateImageKHR },
		{ "eglDestroyImageKHR", (void *)&extensions->eglDestroyImageKHR }
	};
	if ( extensions->EGLKHRImageBase )
		extensions->EGLKHRImageBase = extgl_InitializeFunctions(sizeof(functions)/sizeof(ExtFunction), functions);
}

static void extgl_InitEGLKHRFenceSync(EGLExtensions *extensions) {
	ExtFunction functions[] = {
		{ "eglCreateSyncKHR", (void *)&extensions->eglCreateSyncKHR },
	    { "eglDestroySyncKHR", (void *)&extensions->eglDestroySyncKHR },
	    { "eglClientWaitSyncKHR", (void *)&extensions->eglClientWaitSyncKHR },
	    { "eglSignalSyncKHR", (void *)&extensions->eglSignalSyncKHR },
	    { "eglGetSyncAttribKHR", (void *)&extensions->eglGetSyncAttribKHR }
	};
	if (extensions->EGLKHRFenceSync)
		extensions->EGLKHRFenceSync = extgl_InitializeFunctions(sizeof(functions)/sizeof(ExtFunction), functions);
}

static void extgl_InitEGLNVSync(EGLExtensions *extensions) {
	ExtFunction functions[] = {
		{ "eglCreateFenceSyncNV", (void *)&extensions->eglCreateFenceSyncNV },
	    { "eglDestroySyncNV", (void *)&extensions->eglDestroySyncNV },
	    { "eglFenceNV", (void *)&extensions->eglFenceNV },
	    { "eglClientWaitSyncNV", (void *)&extensions->eglClientWaitSyncNV },
	    { "eglSignalSyncNV", (void *)&extensions->eglSignalSyncNV },
	    { "eglGetSyncAttribNV", (void *)&extensions->eglGetSyncAttribNV }

	};
	if (extensions->EGLNVSync)
		extensions->EGLNVSync = extgl_InitializeFunctions(sizeof(functions)/sizeof(ExtFunction), functions);
}

static void extgl_InitSupportedEGLExtensions(EGLDisplay dpy, EGLExtensions *extensions) {
    const char *extension_string = eglQueryString(dpy, EGL_EXTENSIONS);

    extensions->EGLKHRConfigAttribs = extgl_QueryExtension(extension_string, "EGL_KHR_config_attribs");
    extensions->EGLKHRLockSurface = extgl_QueryExtension(extension_string, "EGL_KHR_lock_surface");
    extensions->EGLKHRImage = extgl_QueryExtension(extension_string, "EGL_KHR_image");
    extensions->EGLKHRVGParentImage = extgl_QueryExtension(extension_string, "EGL_KHR_vg_parent_image");
    extensions->EGLKHRGLTexture2DImage = extgl_QueryExtension(extension_string, "EGL_KHR_gl_texture_2D_image");
    extensions->EGLKHRGLTextureCubemapImage = extgl_QueryExtension(extension_string, "EGL_KHR_gl_texture_cubemap_image");
    extensions->EGLKHRGLTexture3DImage = extgl_QueryExtension(extension_string, "EGL_KHR_gl_texture_3D_image");
    extensions->EGLKHRGLRenderbufferImage = extgl_QueryExtension(extension_string, "EGL_KHR_gl_renderbuffer_image");
    extensions->EGLKHRReusableSync = extgl_QueryExtension(extension_string, "EGL_KHR_reusable_sync");
    extensions->EGLKHRImageBase = extgl_QueryExtension(extension_string, "EGL_KHR_image_base");
    extensions->EGLKHRImagePixmap = extgl_QueryExtension(extension_string, "EGL_KHR_image_pixmap");
    extensions->EGLIMGContextPriority = extgl_QueryExtension(extension_string, "EGL_IMG_context_priority");
    extensions->EGLNVCoverageSample = extgl_QueryExtension(extension_string, "EGL_NV_coverage_sample");
    extensions->EGLNVDepthNonlinear = extgl_QueryExtension(extension_string, "EGL_NV_depth_nonlinear");
    extensions->EGLNVSync = extgl_QueryExtension(extension_string, "EGL_NV_sync");
    extensions->EGLKHRFenceSync = extgl_QueryExtension(extension_string, "EGL_KHR_fence_sync");
}

void extgl_InitEGL(EGLDisplay dpy, EGLExtensions *extensions) {
	extgl_InitSupportedEGLExtensions(dpy, extensions);

    extgl_InitEGLKHRLockSurface(extensions);
    extgl_InitEGLKHRImageBase(extensions);
    extgl_InitEGLKHRFenceSync(extensions);
    extgl_InitEGLNVSync(extensions);
}