
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface EXT_copy_texture_levels {

	void glCopyTextureLevelsAPPLE(@GLuint int destinationTexture, @GLuint int sourceTexture,
	                              int sourceBaseLevel, @GLsizei int sourceLevelCount);

}