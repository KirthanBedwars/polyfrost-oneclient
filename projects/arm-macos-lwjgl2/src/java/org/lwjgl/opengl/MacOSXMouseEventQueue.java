
package org.lwjgl.opengl;

/**
 * An AWT implementation of a LWJGL compatible Mouse event queue.
 */

import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import java.nio.IntBuffer;

import org.lwjgl.BufferUtils;

final class MacOSXMouseEventQueue extends MouseEventQueue {
	private final IntBuffer delta_buffer = BufferUtils.createIntBuffer(2);

	private boolean skip_event;
	private static boolean is_grabbed;
	
	MacOSXMouseEventQueue(Component component) {
		super(component);
	}

	public void setGrabbed(boolean grab) {
		if (is_grabbed != grab) {
			super.setGrabbed(grab);
			warpCursor();
			grabMouse(grab);
		}
	}
	
	private static synchronized void grabMouse(boolean grab) {
		is_grabbed = grab;
		if (!grab)
			nGrabMouse(grab);
	}

	protected void resetCursorToCenter() {
		super.resetCursorToCenter();
		/* Clear accumulated deltas */
		getMouseDeltas(delta_buffer);
	}

	protected void updateDeltas(long nanos) {
		super.updateDeltas(nanos);
		synchronized ( this ) {
			getMouseDeltas(delta_buffer);
			int dx = delta_buffer.get(0);
			int dy = -delta_buffer.get(1);
			if (skip_event) {
				skip_event = false;
				nGrabMouse(isGrabbed());
				return;
			}
			if ( dx != 0 || dy != 0 ) {
				putMouseEventWithCoords((byte)-1, (byte)0, dx, dy, 0, nanos);
				addDelta(dx, dy);
			}
		}
	}

	void warpCursor() {
		synchronized (this) {
			// If we're going to warp the cursor position, we'll skip the next event to avoid bogus delta values
			skip_event = isGrabbed();
		}
		if (isGrabbed()) {
			Rectangle bounds = getComponent().getBounds();
			Point location_on_screen = getComponent().getLocationOnScreen();
			int x = location_on_screen.x + bounds.width/2;
			int y = location_on_screen.y + bounds.height/2;
			nWarpCursor(x, y);
		}
	}

	private static native void getMouseDeltas(IntBuffer delta_buffer);

	private static native void nWarpCursor(int x, int y);

	static native void nGrabMouse(boolean grab);
}