

/**
 * $Id$
 *
 * @version $Revision$
 */

#ifndef __LWJGL_AWT_TOOLS_H
#define __LWJGL_AWT_TOOLS_H

#include <jni.h>
#include <jawt_md.h>

typedef struct {
	JAWT awt;
	JAWT_DrawingSurface* ds;
	JAWT_DrawingSurfaceInfo *dsi;
} AWTSurfaceLock;

#endif

