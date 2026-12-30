
package org.lwjgl.opengl;

import org.lwjgl.util.generator.Dependent;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

@Dependent
public interface ARB_sparse_texture {

	/**
	 * Accepted by the &lt;pname&gt; parameter to TexParameter{i f}{v},
	 * TexParameterI{u}v, GetTexParameter{if}v and GetTexParameterIi{u}v:
	 */
	int GL_TEXTURE_SPARSE_ARB          = 0x91A6,
		GL_VIRTUAL_PAGE_SIZE_INDEX_ARB = 0x91A7;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetTexParameter{if}v and
	 * GetTexParameterIi{u}v:
	 */
	int GL_NUM_SPARSE_LEVELS_ARB = 0x91AA;

	/** Accepted by the &lt;pname&gt; parameter to GetInternalformativ: */
	int GL_NUM_VIRTUAL_PAGE_SIZES_ARB = 0x91A8,
		GL_VIRTUAL_PAGE_SIZE_X_ARB    = 0x9195,
		GL_VIRTUAL_PAGE_SIZE_Y_ARB    = 0x9196,
		GL_VIRTUAL_PAGE_SIZE_Z_ARB    = 0x9197;

	/**
	 * Accepted by the &lt;pname&gt; parameter to GetIntegerv, GetFloatv, GetDoublev,
	 * GetInteger64v, and GetBooleanv:
	 */
	int GL_MAX_SPARSE_TEXTURE_SIZE_ARB                = 0x9198,
		GL_MAX_SPARSE_3D_TEXTURE_SIZE_ARB             = 0x9199,
		GL_MAX_SPARSE_ARRAY_TEXTURE_LAYERS_ARB        = 0x919A,
		GL_SPARSE_TEXTURE_FULL_ARRAY_CUBE_MIPMAPS_ARB = 0x91A9;

	void glTexPageCommitmentARB(@GLenum int target,
	                            int level,
	                            int xoffset,
	                            int yoffset,
	                            int zoffset,
	                            @GLsizei int width,
	                            @GLsizei int height,
	                            @GLsizei int depth,
	                            boolean commit);

	@Dependent("GL_EXT_direct_state_access")
	void glTexturePageCommitmentEXT(@GLuint int texture,
	                                @GLenum int target,
	                                int level,
	                                int xoffset,
	                                int yoffset,
	                                int zoffset,
	                                @GLsizei int width,
	                                @GLsizei int height,
	                                @GLsizei int depth,
	                                boolean commit);

}