
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface NV_texture_multisample {

	/** Accepted by the &lt;pname&gt; parameter of GetTexLevelParameter: */

	int GL_TEXTURE_COVERAGE_SAMPLES_NV = 0x9045,
		GL_TEXTURE_COLOR_SAMPLES_NV    = 0x9046;

	void glTexImage2DMultisampleCoverageNV(@GLenum int target,
	                                       @GLsizei int coverageSamples, @GLsizei int colorSamples,
	                                       int internalFormat,
	                                       @GLsizei int width, @GLsizei int height,
	                                       boolean fixedSampleLocations);

	void glTexImage3DMultisampleCoverageNV(@GLenum int target,
	                                       @GLsizei int coverageSamples, @GLsizei int colorSamples,
	                                       int internalFormat,
	                                       @GLsizei int width, @GLsizei int height, @GLsizei int depth,
	                                       boolean fixedSampleLocations);

	void glTextureImage2DMultisampleNV(@GLuint int texture, @GLenum int target,
	                                   @GLsizei int samples, int internalFormat,
	                                   @GLsizei int width, @GLsizei int height,
	                                   boolean fixedSampleLocations);

	void glTextureImage3DMultisampleNV(@GLuint int texture, @GLenum int target,
	                                   @GLsizei int samples, int internalFormat,
	                                   @GLsizei int width, @GLsizei int height, @GLsizei int depth,
	                                   boolean fixedSampleLocations);

	void glTextureImage2DMultisampleCoverageNV(@GLuint int texture, @GLenum int target,
	                                           @GLsizei int coverageSamples, @GLsizei int colorSamples,
	                                           int internalFormat,
	                                           @GLsizei int width, @GLsizei int height,
	                                           boolean fixedSampleLocations);

	void glTextureImage3DMultisampleCoverageNV(@GLuint int texture, @GLenum int target,
	                                           @GLsizei int coverageSamples, @GLsizei int colorSamples,
	                                           int internalFormat,
	                                           @GLsizei int width, @GLsizei int height, @GLsizei int depth,
	                                           boolean fixedSampleLocations);

}