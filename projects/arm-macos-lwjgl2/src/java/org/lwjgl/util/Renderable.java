
package org.lwjgl.util;

/**
 *
 * Simple interface to things that can be Rendered.
 *
 * @version $Revision$
 * $Id$
 */
public interface Renderable {

	/**
	 * "Render" this thing. This will involve calls to the GL.
	 */
	void render();

}
