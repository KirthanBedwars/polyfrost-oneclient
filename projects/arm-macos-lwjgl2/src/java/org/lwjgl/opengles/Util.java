
package org.lwjgl.opengles;

import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.OpenGLException;

import static org.lwjgl.opengles.EGL.*;
import static org.lwjgl.opengles.GLES20.*;

/**
 * Simple utility class.
 *
 */
public final class Util {

	private Util() {
	}

	/**
	 * Checks for OpenGL ES errors.
	 *
	 * @throws org.lwjgl.opengl.OpenGLException
	 *          if GLES20.glGetError() returns anything else than GLES20.GL_NO_ERROR
	 */
	public static void checkGLError() throws OpenGLException {
		int err = glGetError();
		if ( err != GL_NO_ERROR )
			throw new OpenGLException(err);
	}

	/**
	 * Translates a GL error code to a String describing the error.
	 *
	 * @param error_code the OpenGL ES error code
	 *
	 * @return the error description
	 */
	public static String translateGLErrorString(int error_code) {
		switch ( error_code ) {
			case GL_NO_ERROR:
				return "No error";
			case GL_INVALID_ENUM:
				return "Invalid enum";
			case GL_INVALID_VALUE:
				return "Invalid value";
			case GL_INVALID_OPERATION:
				return "Invalid operation";
			case GL_OUT_OF_MEMORY:
				return "Out of memory";
			default:
				return null;
		}
	}

	/**
	 * Checks for EGL errors.
	 *
	 * @throws org.lwjgl.LWJGLException if EGL.eglGetError() returns anything else than EGL.EGL_SUCCESS
	 */
	static void checkEGLError() throws LWJGLException {
		int err = eglGetError();
		if ( err != EGL_SUCCESS )
			throw new LWJGLException(translateEGLErrorString(err));
	}

	/**
	 * Translates an EGL error code to a String describing the error.
	 *
	 * @param error_code the EGL error code
	 *
	 * @return the error description
	 */
	static String translateEGLErrorString(int error_code) {
		switch ( error_code ) {
			case EGL_NOT_INITIALIZED:
				return "EGL not initialized";
			case EGL_BAD_ACCESS:
				return "Bad access";
			case EGL_BAD_ALLOC:
				return "Bad allocation";
			case EGL_BAD_ATTRIBUTE:
				return "Bad attribute";
			case EGL_BAD_CONFIG:
				return "Bad config";
			case EGL_BAD_CONTEXT:
				return "Bad EGL context";
			case EGL_BAD_CURRENT_SURFACE:
				return "Bad current EGL surface";
			case EGL_BAD_DISPLAY:
				return "Bad EGL display";
			case EGL_BAD_MATCH:
				return "Bad match";
			case EGL_BAD_NATIVE_PIXMAP:
				return "Bad native pixmap";
			case EGL_BAD_NATIVE_WINDOW:
				return "Bad native window";
			case EGL_BAD_PARAMETER:
				return "Bad parameter";
			case EGL_BAD_SURFACE:
				return "Bad EGL surface";
			case EGL_CONTEXT_LOST:
				return "EGL context lost";
			default:
				return null;
		}
	}

}