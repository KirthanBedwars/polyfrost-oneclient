

/**
 * $Id$
 *
 * @version $Revision$
 */

#ifndef __LWJGL_CONTEXT_H
#define __LWJGL_CONTEXT_H

#include "Window.h"
#include "extgl.h"
#include "extgl_wgl.h"

typedef struct {
	union {
		HWND hwnd;
		HPBUFFERARB pbuffer;
	} u;
	HDC drawable_hdc;
	WGLExtensions extensions;
} WindowsPeerInfo;

/*
 * Register the LWJGL window class.
 * Returns true for success, or false for failure
 */
extern bool registerWindow(WNDPROC win_proc, LPCTSTR class_name);

extern bool applyPixelFormat(JNIEnv *env, HDC hdc, int iPixelFormat);

/*
 * Close the window
 */
extern void closeWindow(HWND *hwnd, HDC *hdc);

/**
 * Create a dummy window suitable to create contexts from
 */
extern HWND createDummyWindow(int x, int y);

/**
 * Return appropriate window and extended style flags from the given fullscreen and undecorated property
 */
extern void getWindowFlags(DWORD *windowflags_return, DWORD *exstyle_return, bool undecorated, bool child_window);

/*
 * Create a window with the specified position, size, and
 * fullscreen attribute. The window will have DirectInput associated
 * with it.
 *
 * Returns true for success, or false for failure
 */
extern HWND createWindow(LPCTSTR window_class_name, int x, int y, int width, int height, bool undecorated, bool child_window, HWND parent);

extern int findPixelFormatOnDC(JNIEnv *env, HDC hdc, int origin_x, int origin_y, jobject pixel_format, jobject pixelFormatCaps, bool use_hdc_bpp, bool window, bool pbuffer, bool double_buffer);

#endif
