

/**
 * $Id: org_lwjgl_opengl_MacOSXNativeKeyboard.m 3055 2012-08-29 0:46:00Z mojang $
 *
 * Mac OS X native keyboard functions.
 *
 * @version $Revision: 3055 $
 */

#import <AppKit/NSApplication.h>
#import <Cocoa/Cocoa.h>
#import <jni.h>
#import <unistd.h>
#import "common_tools.h"
#import "org_lwjgl_opengl_MacOSXNativeMouse.h"
#import "context.h"

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_MacOSXNativeMouse_nGrabMouse(JNIEnv *env, jclass this, jboolean grab) {
	CGAssociateMouseAndMouseCursorPosition(grab == JNI_TRUE ? FALSE : TRUE);
	if (grab) {
		CGDisplayHideCursor(kCGDirectMainDisplay);
	}
	else {
		CGDisplayShowCursor(kCGDirectMainDisplay);
	}
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_MacOSXNativeMouse_nSetCursorPosition(JNIEnv *env, jclass this, jobject window_handle, jint x, jint y) {
	MacOSXWindowInfo *window_info = (MacOSXWindowInfo *)(*env)->GetDirectBufferAddress(env, window_handle);
    
	CGPoint p;
	
	if (window_info->fullscreen) {
		NSPoint point = NSMakePoint(x, y);
		
		// convert point to window/screen coordinates
		point = [window_info->view convertPoint:point fromView:nil];
		
		p.x = point.x;
		p.y = point.y;
	}
	else {
		NSRect screenRect = [[window_info->window screen] frame];
		NSRect viewRect = [window_info->view frame];
		NSRect winRect = [window_info->window frame];
		
		// get window coords of the view origin
		NSPoint viewPoint = [window_info->view convertPoint:viewRect.origin fromView:nil];
		
		// convert y to screen coordinates, origin bottom left
		p.y = winRect.origin.y + viewPoint.y + (viewRect.size.height - y - 1);
		
		p.x = winRect.origin.x + viewPoint.x + x;
		// flip y coordinates (origin top left) to allow use with CGDisplayMoveCursorToPoint
		p.y = screenRect.size.height - p.y - 1;
	}
	
	CGDisplayMoveCursorToPoint(CGMainDisplayID(), p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_MacOSXNativeMouse_nRegisterMouseListener(JNIEnv *env, jobject _this, jobject window_handle) {
	MacOSXWindowInfo *window_info = (MacOSXWindowInfo *)(*env)->GetDirectBufferAddress(env, window_handle);
	[window_info->window setAcceptsMouseMovedEvents:YES];
	window_info->jmouse = (*env)->NewGlobalRef(env, _this);
	
	// since initial mouse location is not reported until mouse is moved 
	// manually get the mouse location and report it with a fake event
	NSPoint mouseLocation = [window_info->window mouseLocationOutsideOfEventStream];
    mouseLocation = [window_info->view convertPoint:mouseLocation fromView:nil];
	
	NSEvent *mouseLocationEvent = [NSEvent
								   mouseEventWithType:NSMouseMoved
								   location:mouseLocation
								   modifierFlags:NSMouseMovedMask
								   timestamp:0
								   windowNumber:[window_info->window windowNumber]
								   context:nil
								   eventNumber:0
								   clickCount:0
								   pressure:0];
	
	[window_info->view mouseMoved:mouseLocationEvent];
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_MacOSXNativeMouse_nUnregisterMouseListener(JNIEnv *env, jobject this, jobject window_handle) {
	MacOSXWindowInfo *window_info = (MacOSXWindowInfo *)(*env)->GetDirectBufferAddress(env, window_handle);
	[window_info->window setAcceptsMouseMovedEvents:NO];
	window_info->jmouse = nil;
}

JNIEXPORT jlong JNICALL Java_org_lwjgl_opengl_MacOSXNativeMouse_nCreateCursor(JNIEnv *env, jobject _this, jint width, jint height, jint x_hotspot, jint y_hotspot, jint num_images, jobject image_buffer, jint images_offset, jobject delay_buffer, jint delays_offset) {
	NSAutoreleasePool *pool = [[NSAutoreleasePool alloc] init];
	
	jlong *bytes = (jint *)(*env)->GetDirectBufferAddress(env, image_buffer) + images_offset;
	
	NSBitmapImageRep *bitmap = [[[NSBitmapImageRep alloc]
								initWithBitmapDataPlanes:NULL
								pixelsWide:width pixelsHigh:height
								bitsPerSample:8
								samplesPerPixel:4
								hasAlpha:YES
								isPlanar:NO
								colorSpaceName:NSDeviceRGBColorSpace
								bitmapFormat:NSAlphaNonpremultipliedBitmapFormat
								bytesPerRow:width*4
								bitsPerPixel:32] autorelease];
	memcpy((void*)bitmap.bitmapData, (void*)bytes, width*height*4);
	
	NSImage *image = [[[NSImage alloc] initWithSize:NSMakeSize(width, height)] autorelease];
	
	[image addRepresentation:bitmap];
	
	
	NSCursor *cursor = [[NSCursor alloc] initWithImage:image hotSpot:NSMakePoint(x_hotspot, y_hotspot)];
	
	[pool release];
	
	return (jlong)cursor;
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_MacOSXNativeMouse_nDestroyCursor(JNIEnv *env, jobject _this, jlong cursor_pointer) {
	if (cursor_pointer != 0) {
		NSCursor *cursor = (NSCursor *)cursor_pointer;
		[cursor release];
	}
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_MacOSXNativeMouse_nSetCursor(JNIEnv *env, jobject _this, jlong cursor_pointer) {
	if (cursor_pointer == 0) {
		// restore default cursor
		[[NSCursor arrowCursor] performSelectorOnMainThread:@selector(set) withObject:nil waitUntilDone:NO];
	}
	else {
		NSCursor *cursor = (NSCursor *)cursor_pointer;
		[cursor performSelectorOnMainThread:@selector(set) withObject:nil waitUntilDone:NO];
	}
}
