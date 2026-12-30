
#ifndef _EXTGL_EGL_H
#define _EXTGL_EGL_H

#include "extgl.h"
#include "common_tools.h"

#include <EGL/eglext.h>

typedef struct {
    bool EGLKHRConfigAttribs;
    bool EGLKHRLockSurface;
    bool EGLKHRImage;
    bool EGLKHRVGParentImage;
    bool EGLKHRGLTexture2DImage;
    bool EGLKHRGLTextureCubemapImage;
    bool EGLKHRGLTexture3DImage;
    bool EGLKHRGLRenderbufferImage;
    bool EGLKHRFenceSync;
    bool EGLKHRReusableSync;
    bool EGLKHRImageBase;
    bool EGLKHRImagePixmap;
    bool EGLIMGContextPriority;
    bool EGLNVCoverageSample;
    bool EGLNVDepthNonlinear;
    bool EGLNVSync;

    PFNEGLLOCKSURFACEKHRPROC eglLockSurfaceKHR;
    PFNEGLUNLOCKSURFACEKHRPROC eglUnlockSurfaceKHR;

    PFNEGLCREATEIMAGEKHRPROC eglCreateImageKHR;
    PFNEGLDESTROYIMAGEKHRPROC eglDestroyImageKHR;

    PFNEGLCREATESYNCKHRPROC eglCreateSyncKHR;
    PFNEGLDESTROYSYNCKHRPROC eglDestroySyncKHR;
    PFNEGLCLIENTWAITSYNCKHRPROC eglClientWaitSyncKHR;
    PFNEGLSIGNALSYNCKHRPROC eglSignalSyncKHR;
    PFNEGLGETSYNCATTRIBKHRPROC eglGetSyncAttribKHR;

    PFNEGLCREATEFENCESYNCNVPROC eglCreateFenceSyncNV;
    PFNEGLDESTROYSYNCNVPROC eglDestroySyncNV;
    PFNEGLFENCENVPROC eglFenceNV;
    PFNEGLCLIENTWAITSYNCNVPROC eglClientWaitSyncNV;
    PFNEGLSIGNALSYNCNVPROC eglSignalSyncNV;
    PFNEGLGETSYNCATTRIBNVPROC eglGetSyncAttribNV;
} EGLExtensions;

extern void extgl_InitEGL(EGLDisplay dpy, EGLExtensions *extensions);

#endif
