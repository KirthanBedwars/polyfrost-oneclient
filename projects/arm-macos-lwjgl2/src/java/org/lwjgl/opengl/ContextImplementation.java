
package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

import org.lwjgl.LWJGLException;

/**
 * <p/>
 * Context implementation interface.
 * <p/>
 *
 * @version $Revision$
 * $Id$
 */
interface ContextImplementation {
	/**
	 * Create a context.
	 */
	ByteBuffer create(PeerInfo peer_info, IntBuffer attribs, ByteBuffer shared_context_handle) throws LWJGLException;

	/**
	 * Swap the buffers of the current context.  Only valid for double-buffered contexts.
	 */
	void swapBuffers() throws LWJGLException;

	/**
	 * Release the context from its drawable, if any.
	 */
	void releaseDrawable(ByteBuffer context_handle) throws LWJGLException;

	/**
	 * Release the current context (if any). After this call, no context is current.
	 */
	void releaseCurrentContext() throws LWJGLException;

	/**
	 * Update the context. Should be called whenever it's drawable is moved or resized
	 */
	void update(ByteBuffer context_handle);

	/**
	 * Query whether the context is current
	 */
	void makeCurrent(PeerInfo peer_info, ByteBuffer handle) throws LWJGLException;

	/**
	 * Query whether the context is current
	 */
	boolean isCurrent(ByteBuffer handle) throws LWJGLException;

	void setSwapInterval(int value);

	/**
	 * Destroys the Context.
	 */
	void destroy(PeerInfo peer_info, ByteBuffer handle) throws LWJGLException;
}
