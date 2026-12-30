
 
/**
 * $Id$
 *
 * Include file to access public window features
 *
 * @version $Revision$
 */

#ifndef _LWJGL_CONTEXT_H_INCLUDED_
#define _LWJGL_CONTEXT_H_INCLUDED_

#include <jni.h>
#include <X11/X.h>
#include <X11/Xlib.h>
#include <X11/Xutil.h>
#include "extgl_glx.h"

typedef struct {
	VisualID visualid;
	int depth;
} GLXConfig;

typedef struct {
	GLXFBConfigID config_id;
} GLX13Config;

typedef struct {
	Display *display;
	int screen;
	GLXDrawable drawable;
	// This flag determines the appropriate glx struct
	bool glx13;
	union {
		GLXConfig glx_config;
		GLX13Config glx13_config;
	} config;
} X11PeerInfo;

/* GLX 1.3 chooser */
extern GLXFBConfig *chooseVisualGLX13(JNIEnv *env, Display *disp, int screen, jobject pixel_format, bool use_display_bpp, int drawable_type, bool double_buffer);

/* Default GLX chooser*/
extern XVisualInfo *chooseVisualGLX(JNIEnv *env, Display *disp, int screen, jobject pixel_format, bool use_display_bpp, bool double_buffer);

extern XVisualInfo *getVisualInfoFromPeerInfo(JNIEnv *env, X11PeerInfo *peer_info);
extern GLXFBConfig *getFBConfigFromPeerInfo(JNIEnv *env, X11PeerInfo *peer_info);

extern bool initPeerInfo(JNIEnv *env, jobject peer_info_handle, Display *display, int screen, jobject pixel_format, bool use_display_bpp, int drawable_type, bool double_buffered, bool force_glx13);

#endif /* _LWJGL_CONTEXT_H_INCLUDED_ */
