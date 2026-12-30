

/**
 * $Id$
 *
 * Linux Pbuffer.
 *
 * @version $Revision$
 */

#include <stdlib.h>
#include "org_lwjgl_opengl_LinuxPbufferPeerInfo.h"
#include "org_lwjgl_opengl_Pbuffer.h"
#include "extgl.h"
#include "context.h"
#include "common_tools.h"

JNIEXPORT jint JNICALL Java_org_lwjgl_opengl_LinuxDisplay_nGetPbufferCapabilities
  (JNIEnv *env, jclass clazz, jlong display, jint screen)
{
	Display *disp = (Display *)(intptr_t)display;
	GLXExtensions extension_flags;
	if (!extgl_InitGLX(disp, screen, &extension_flags))
		return 0;
	// Only support the GLX 1.3 Pbuffers and ignore the GLX_SGIX_pbuffer extension
	return extension_flags.GLX13 ? org_lwjgl_opengl_Pbuffer_PBUFFER_SUPPORTED : 0;
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_LinuxPbufferPeerInfo_nInitHandle
  (JNIEnv *env, jclass clazz, jlong display, jint screen, jobject peer_info_handle, jint width, jint height, jobject pixel_format) {
	Display *disp = (Display *)(intptr_t)display;
	GLXExtensions extension_flags;
	if (!extgl_InitGLX(disp, screen, &extension_flags) || !extension_flags.GLX13) {
		throwException(env, "No Pbuffer support");
		return;
	}
	bool result = initPeerInfo(env, peer_info_handle, disp, screen, pixel_format, false, GLX_PBUFFER_BIT, false, true);
	if (!result)
		return;
	const int buffer_attribs[] = {GLX_PBUFFER_WIDTH, width,
				      GLX_PBUFFER_HEIGHT, height,
				      GLX_PRESERVED_CONTENTS, True,
				      GLX_LARGEST_PBUFFER, False,
					  None, None};

	X11PeerInfo *peer_info = (X11PeerInfo *)(*env)->GetDirectBufferAddress(env, peer_info_handle);
	GLXFBConfig *config = getFBConfigFromPeerInfo(env, peer_info);
	if (config != NULL) {
		GLXPbuffer buffer = lwjgl_glXCreatePbuffer(peer_info->display, *config, buffer_attribs);
		XFree(config);
		peer_info->drawable = buffer;
	}
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_LinuxPbufferPeerInfo_nDestroy
  (JNIEnv *env, jclass clazz, jobject peer_info_handle) {
	X11PeerInfo *peer_info = (X11PeerInfo *)(*env)->GetDirectBufferAddress(env, peer_info_handle);
	lwjgl_glXDestroyPbuffer(peer_info->display, peer_info->drawable);
}
