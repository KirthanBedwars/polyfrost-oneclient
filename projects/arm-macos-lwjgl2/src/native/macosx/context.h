

/**
 * $Id$
 *
 * Base Win32 display
 *
 * @version $Revision$
 */

#ifndef __LWJGL_CONTEXT_H
#define __LWJGL_CONTEXT_H

#include <Cocoa/Cocoa.h>
#include <OpenGL/gl.h>
#include <OpenGL/glext.h>
#include "common_tools.h"
#include <jawt_md.h>

enum {
	NSControlLeftKeyMask =      0x0001,
	NSControlRightKeyMask =     0x2000,
	NSShiftLeftKeyMask =        0x0002,
	NSShiftRightKeyMask =       0x0004,
	NSCommandLeftKeyMask =		0x0008,
	NSCommandRightKeyMask =		0x0010,
	NSAlternateLeftKeyMask =    0x0020,
	NSAlternateRightKeyMask =   0x0040
};

@class NSOpenGLContext, NSOpenGLPixelFormat, MacOSXOpenGLView, MacOSXKeyableWindow;

typedef struct {
	MacOSXKeyableWindow *window;

	NSRect display_rect;

	MacOSXOpenGLView *view;
	NSOpenGLContext *context;
	
	// Native objects for Java callbacks
	jobject jdisplay;
	jobject jmouse;
	jobject jkeyboard;
	
	jboolean fullscreen;
	jboolean undecorated;
	jboolean resizable;
	jboolean parented;

	jboolean enableFullscreenModeAPI;
	jboolean enableHighDPI;
	
	jboolean resized;
	
} MacOSXWindowInfo;

@interface MacOSXOpenGLView : NSView
{
	@public
	MacOSXWindowInfo*       _parent;

	@private
	NSOpenGLContext*        _openGLContext;
	NSOpenGLPixelFormat*    _pixelFormat;
	NSTrackingArea *		_trackingArea;
}

+ (NSOpenGLPixelFormat*)defaultPixelFormat;
- (BOOL)windowShouldClose:(id)sender;
- (NSApplicationTerminateReply)applicationShouldTerminate:(NSApplication *)sender;
- (id)initWithFrame:(NSRect)frameRect pixelFormat:(NSOpenGLPixelFormat*)format;
- (void)setOpenGLContext:(NSOpenGLContext*)context;
- (NSOpenGLContext*)openGLContext;
- (void)clearGLContext;
- (void)prepareOpenGL;
- (void)update;
- (void)lockFocus;
- (void)setPixelFormat:(NSOpenGLPixelFormat*)pixelFormat;
- (NSOpenGLPixelFormat*)pixelFormat;
- (void)setParent:(MacOSXWindowInfo*)parent;
- (BOOL)acceptsFirstResponder;
@end

@interface GLLayer : CAOpenGLLayer {
	@public
	JAWT_DrawingSurfaceInfo *macosx_dsi;
	JAWT_Rectangle canvasBounds;
	MacOSXWindowInfo *window_info;
	bool setViewport;
	bool autoResizable;
	
	@private
	CGLContextObj contextObject;
	int fboID;
	int imageRenderBufferID;
	int depthRenderBufferID;
	int fboWidth;
	int fboHeight;
}

- (void) attachLayer;
- (void) removeLayer;
- (void) blitFrameBuffer;

- (int) getWidth;
- (int) getHeight;
@end

typedef struct {
	bool isCALayer;
	bool isWindowed;
	MacOSXWindowInfo *window_info;
	NSOpenGLPixelFormat *pixel_format;
	NSOpenGLPixelBuffer *pbuffer;
	NSView *parent;
	GLLayer *glLayer;
} MacOSXPeerInfo;

@interface MacOSXKeyableWindow : NSWindow
+ (void)createWindow;
+ (void)destroyWindow;
- (BOOL)canBecomeKeyWindow;
@end

NSOpenGLPixelFormat *choosePixelFormat(JNIEnv *env, jobject pixel_format, bool gl32, bool use_display_bpp, bool support_window, bool support_pbuffer, bool double_buffered);
#endif
