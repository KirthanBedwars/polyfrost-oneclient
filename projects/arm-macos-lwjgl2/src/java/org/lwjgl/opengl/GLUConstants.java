
package org.lwjgl.opengl;

import static org.lwjgl.opengl.GL11.*;

/**
 * <p/>
 * GLU constants.
 *
 * @version $Revision$
 * $Id$
 */
public interface GLUConstants {

	/* Errors: (return value 0 = no error) */
	int GLU_INVALID_ENUM = 100900;
	int GLU_INVALID_VALUE = 100901;
	int GLU_OUT_OF_MEMORY = 100902;
	int GLU_INCOMPATIBLE_GL_VERSION = 100903;

	/* StringName */
	int GLU_VERSION = 100800;
	int GLU_EXTENSIONS = 100801;

	/* Boolean */
	int GLU_TRUE = GL_TRUE;
	int GLU_FALSE = GL_FALSE;

}
