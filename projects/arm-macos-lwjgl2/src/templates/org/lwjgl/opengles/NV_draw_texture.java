
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.GLfloat;
import org.lwjgl.util.generator.opengl.GLuint;

public interface NV_draw_texture {

	void glDrawTextureNV(@GLuint int texture, @GLuint int sampler,
	                     @GLfloat float x0, @GLfloat float y0,
	                     @GLfloat float x1, @GLfloat float y1,
	                     @GLfloat float z,
	                     @GLfloat float s0, @GLfloat float t0,
	                     @GLfloat float s1, @GLfloat float t1);

}