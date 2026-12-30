
package org.lwjgl.util;

/**
 * Readonly interface for Rectangles
 * @version $Revision$
 * $Id$
 */
public interface ReadableRectangle extends ReadableDimension, ReadablePoint {

	/**
	 * Copy this readable rectangle's bounds into a destination Rectangle
	 * @param dest The destination Rectangle, or null, to create a new Rectangle
	 */
	void getBounds(WritableRectangle dest);

}
