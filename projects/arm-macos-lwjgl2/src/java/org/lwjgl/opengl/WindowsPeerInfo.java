
package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

import org.lwjgl.LWJGLException;

/**
 *
 * @version $Revision$
 * $Id$
 */
abstract class WindowsPeerInfo extends PeerInfo {
	protected WindowsPeerInfo() {
		super(createHandle());
	}
	private static native ByteBuffer createHandle();

	protected static int choosePixelFormat(long hdc, int origin_x, int origin_y, PixelFormat pixel_format, IntBuffer pixel_format_caps, boolean use_hdc_bpp, boolean support_window, boolean support_pbuffer, boolean double_buffered) throws LWJGLException {
		return nChoosePixelFormat(hdc, origin_x, origin_y, pixel_format, pixel_format_caps, use_hdc_bpp, support_window, support_pbuffer, double_buffered);
	}
	private static native int nChoosePixelFormat(long hdc, int origin_x, int origin_y, PixelFormat pixel_format, IntBuffer pixel_format_caps, boolean use_hdc_bpp, boolean support_window, boolean support_pbuffer, boolean double_buffered) throws LWJGLException;
	protected static native void setPixelFormat(long hdc, int pixel_format) throws LWJGLException;

	public final long getHdc() {
		return nGetHdc(getHandle());
	}
	private static native long nGetHdc(ByteBuffer handle);

	public final long getHwnd() {
		return nGetHwnd(getHandle());
	}
	private static native long nGetHwnd(ByteBuffer handle);
}
