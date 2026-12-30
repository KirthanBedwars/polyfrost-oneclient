
package org.lwjgl.opengles;

import org.lwjgl.LWJGLException;
import org.lwjgl.MemoryUtil;

import java.nio.IntBuffer;

import static org.lwjgl.opengles.EGL.*;

/** EGL_KHR_fence_sync wrapper class. */
public final class EGLKHRFenceSync {

	/**
	 * Accepted by the &lt;type&gt; parameter of eglCreateSyncKHR, and returned
	 * in &lt;value&gt; when eglGetSyncAttribKHR is called with &lt;attribute&gt;
	 * EGL_SYNC_TYPE_KHR:
	 */
	public static final int EGL_SYNC_FENCE_KHR = 0x30F9;

	/** Accepted by the &lt;attribute&gt; parameter of eglGetSyncAttribKHR: */
	public static final int EGL_SYNC_TYPE_KHR = 0x30F7,
		EGL_SYNC_STATUS_KHR                   = 0x30F1,
		EGL_SYNC_CONDITION_KHR                = 0x30F8;

	/**
	 * Returned in &lt;value&gt; when eglGetSyncAttribKHR is called with
	 * &lt;attribute&gt; EGL_SYNC_STATUS_KHR:
	 */
	public static final int EGL_SIGNALED_KHR = 0x30F2,
		EGL_UNSIGNALED_KHR                   = 0x30F3;

	/**
	 * Returned in &lt;value&gt; when eglGetSyncAttribKHR is called with
	 * &lt;attribute&gt; EGL_SYNC_CONDITION_KHR:
	 */
	public static final int EGL_SYNC_PRIOR_COMMANDS_COMPLETE_KHR = 0x30F0;

	/** Accepted in the &lt;flags&gt; parameter of eglClientWaitSyncKHR: */
	public static final int EGL_SYNC_FLUSH_COMMANDS_BIT_KHR = 0x0001;

	/** Accepted in the &lt;timeout&gt; parameter of eglClientWaitSyncKHR: */
	public static final long EGL_FOREVER_KHR = 0xFFFFFFFFFFFFFFFFl;

	/** Returned by eglClientWaitSyncKHR: */
	public static final int EGL_TIMEOUT_EXPIRED_KHR = 0x30F5,
		EGL_CONDITION_SATISFIED_KHR                 = 0x30F6;

	/** Returned by eglCreateSyncKHR in the event of an error: */
	public static final long EGL_NO_SYNC_KHR = 0;

	static {
		initNativeStubs();
	}

	private EGLKHRFenceSync() {
	}

	private static native void initNativeStubs();

	/**
	 * Creates a fence sync object for the specified EGL display and returns
	 * a handle to the new object.
	 *
	 * @param dpy         the EGL display
	 * @param type        the sync type
	 * @param attrib_list an attribute list (may be null)
	 *
	 * @return the created fence sync object
	 *
	 * @throws org.lwjgl.LWJGLException if an EGL error occurs.
	 */
	public static EGLSyncKHR eglCreateSyncKHR(EGLDisplay dpy, int type, IntBuffer attrib_list) throws LWJGLException {
		checkAttribList(attrib_list);

		final long pointer = neglCreateSyncKHR(dpy.getPointer(), type, MemoryUtil.getAddressSafe(attrib_list));

		if ( pointer == EGL_NO_SYNC_KHR )
			throwEGLError("Failed to create KHR fence sync object.");

		return new EGLSyncKHR(pointer);
	}

	private static native long neglCreateSyncKHR(long dpy_ptr, int type, long attrib_list);

	/**
	 * Destroys an existing sync object.
	 *
	 * @param sync the sync object
	 *
	 * @throws org.lwjgl.LWJGLException if an EGL error occurs.
	 */
	public static void eglDestroySyncKHR(EGLDisplay dpy, EGLSyncKHR sync) throws LWJGLException {
		if ( !neglDestroySyncKHR(dpy.getPointer(), sync.getPointer()) )
			throwEGLError("Failed to destroy KHR fence sync object.");
	}

	private static native boolean neglDestroySyncKHR(long dpy_ptr, long sync_ptr);

	/**
	 * Blocks the calling thread until the specified sync object is
	 * signaled, or until a specified timeout value expires.
	 *
	 * @param sync    the sync object
	 * @param flags   the block flags
	 * @param timeout the block timeout
	 *
	 * @return the sync object status
	 *
	 * @throws org.lwjgl.LWJGLException if an EGL error occurs.
	 */
	public static int eglClientWaitSyncKHR(EGLDisplay dpy, EGLSyncKHR sync, int flags, long timeout) throws LWJGLException {
		final int status = neglClientWaitSyncKHR(dpy.getPointer(), sync.getPointer(), flags, timeout);

		if ( status == EGL_FALSE )
			throwEGLError("Failed to block on KHR fence sync object.");

		return status;
	}

	private static native int neglClientWaitSyncKHR(long dpy_ptr, long sync_ptr, int flags, long timeout);

	/**
	 * Returns the value of the sync object attribute.
	 *
	 * @param sync      the sync object
	 * @param attribute the attribute to query
	 *
	 * @return the attribute value
	 *
	 * @throws org.lwjgl.LWJGLException if an EGL error occurs.
	 */
	public static int eglGetSyncAttribKHR(EGLDisplay dpy, EGLSyncKHR sync, int attribute) throws LWJGLException {
		final IntBuffer value = APIUtil.getBufferInt();

		if ( !neglGetSyncAttribKHR(dpy.getPointer(), sync.getPointer(), attribute, MemoryUtil.getAddress(value)) )
			throwEGLError("Failed to get KHR fence sync object attribute.");

		return value.get(0);
	}

	private static native boolean neglGetSyncAttribKHR(long dpy_ptr, long sync_ptr, int attribute, long value);

}