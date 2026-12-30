

/**
 * $Id$
 *
 * @version $Revision$
 */

#include <jni.h>
#include <X11/X.h>
#include <X11/Xlib.h>
#include <X11/Xutil.h>
#include "org_lwjgl_opengl_LinuxCanvasImplementation.h"
#include "extgl_glx.h"
#include "context.h"

JNIEXPORT jint JNICALL Java_org_lwjgl_opengl_LinuxCanvasImplementation_nFindVisualIDFromFormat
	(JNIEnv *env, jclass clazz, jlong display, jint screen, jobject pixel_format) {
	Display *disp = (Display *)(intptr_t)display;
	GLXExtensions extension_flags;
	if (!extgl_InitGLX(disp, screen, &extension_flags)) {
		throwException(env, "Could not initialize GLX");
		return -1;
	}
	XVisualInfo *vis_info = chooseVisualGLX(env, disp, screen, pixel_format, true, true);
	if (vis_info == NULL) {
		throwException(env, "Could not choose a VisualInfo");
		return -1;
	}
	
	VisualID vis_id = vis_info->visualid;
	XFree(vis_info);
	return vis_id;
}
