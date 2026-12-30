
package org.lwjgl.opengl;

import org.lwjgl.util.generator.opengl.GLbitfield;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLsizei;
import org.lwjgl.util.generator.opengl.GLuint;

public interface AMD_sparse_texture {

	/** Accepted by the &lt;flags&gt; parameter to TexStorageSparseAMD and TextureStorageSparseAMD: */
	int GL_TEXTURE_STORAGE_SPARSE_BIT_AMD = 0x00000001;

	/** Accepted by the &lt;pname&gt; parameter to GetInternalformativ: */
	int GL_VIRTUAL_PAGE_SIZE_X_AMD = 0x9195,
		GL_VIRTUAL_PAGE_SIZE_Y_AMD = 0x9196,
		GL_VIRTUAL_PAGE_SIZE_Z_AMD = 0x9197;

	/**
	 * Accepted by the &lt;pname&gt; parameter to GetIntegerv, GetFloatv, GetDoublev,
	 * GetInteger64v, and GetBooleanv:
	 */
	int GL_MAX_SPARSE_TEXTURE_SIZE_AMD     = 0x9198,
		GL_MAX_SPARSE_3D_TEXTURE_SIZE_AMD  = 0x9199,
		GL_MAX_SPARSE_ARRAY_TEXTURE_LAYERS = 0x919A;

	/** Accepted by the &lt;pname&gt; parameter of GetTexParameter{if}v: */
	int GL_MIN_SPARSE_LEVEL_AMD = 0x919B;

	/**
	 * Accepted by the &lt;pname&gt; parameter of TexParameter{if}{v} and
	 * GetTexParameter{if}v:
	 */
	int GL_MIN_LOD_WARNING_AMD = 0x919C;

	void glTexStorageSparseAMD(@GLenum int target,
	                           @GLenum int internalFormat,
	                           @GLsizei int width,
	                           @GLsizei int height,
	                           @GLsizei int depth,
	                           @GLsizei int layers,
	                           @GLbitfield int flags);

	void glTextureStorageSparseAMD(@GLuint int texture,
	                               @GLenum int target,
	                               @GLenum int internalFormat,
	                               @GLsizei int width,
	                               @GLsizei int height,
	                               @GLsizei int depth,
	                               @GLsizei int layers,
	                               @GLbitfield int flags);

}