

/**
 *
 * Include file to access public window features
 *
 * @version $Revision: 2985 $
 */

#ifndef _LWJGL_CONTEXT_H_INCLUDED_
#define _LWJGL_CONTEXT_H_INCLUDED_

#include <jni.h>
#include <X11/Xlib.h>
#include "extgl.h"

typedef struct {
	Display *display;
	int screen;
	jlong drawable;
} X11PeerInfo;

extern bool initPeerInfo(JNIEnv *env, jobject peer_info_handle, Display *display, int screen);

#endif /* _LWJGL_CONTEXT_H_INCLUDED_ */
