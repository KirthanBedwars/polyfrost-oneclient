
package org.lwjgl.opengles;

import org.lwjgl.PointerWrapperAbstract;

/**
 * This class is a wrapper around a GLsync pointer.
 *
 */
public final class GLSync extends PointerWrapperAbstract {

	GLSync(final long sync) {
		super(sync);
	}

}