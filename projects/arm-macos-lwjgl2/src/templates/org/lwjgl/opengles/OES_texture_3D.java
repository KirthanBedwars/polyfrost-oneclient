
package org.lwjgl.opengles;

import org.lwjgl.util.generator.Check;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;

public interface OES_texture_3D {

	/**
	 * Accepted by the &lt;target&gt; parameter of TexImage3DOES, TexSubImage3DOES,
	 * CopyTexSubImage3DOES, CompressedTexImage3DOES and
	 * CompressedTexSubImage3DOES, GetTexParameteriv, and GetTexParameterfv:
	 */
	int GL_TEXTURE_3D_OES = 0x806F;

	/**
	 * Accepted by the &lt;pname&gt; parameter of TexParameteriv, TexParameterfv,
	 * GetTexParameteriv, and GetTexParameterfv:
	 */
	int GL_TEXTURE_WRAP_R_OES = 0x8072;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, and
	 * GetFloatv:
	 */
	int GL_MAX_3D_TEXTURE_SIZE_OES = 0x8073,
		GL_TEXTURE_BINDING_3D_OES  = 0x806A;

	void glTexImage3DOES(@GLenum int target, int level,
	                     @GLenum int internalFormat, @GLsizei int width, @GLsizei int height, @GLsizei int depth, int border,
	                     @GLenum int format, @GLenum int type,
	                     @Check(value = "GLChecks.calculateTexImage3DStorage(pixels, format, type, width, height, depth)", canBeNull = true)
	                     @Const @GLbyte @GLshort @GLint @GLfloat Buffer pixels);

	void glTexSubImage3DOES(@GLenum int target, int level,
	                        int xoffset, int yoffset, int zoffset,
	                        @GLsizei int width, @GLsizei int height, @GLsizei int depth,
	                        @GLenum int format, @GLenum int type,
	                        @Check("GLChecks.calculateImageStorage(pixels, format, type, width, height, depth)")
	                        @Const @GLbyte @GLshort @GLint @GLfloat Buffer pixels);

	void glCopyTexSubImage3DOES(@GLenum int target, int level, int xoffset, int yoffset, int zoffset, int x, int y, @GLsizei int width, @GLsizei int height);

	void glCompressedTexImage3DOES(@GLenum int target, int level, @GLenum int internalformat,
	                               @GLsizei int width, @GLsizei int height, @GLsizei int depth,
	                               int border, @GLsizei int imageSize,
	                               @Check @Const @GLvoid ByteBuffer data);

	void glCompressedTexSubImage3DOES(@GLenum int target, int level,
	                                  int xoffset, int yoffset, int zoffset,
	                                  @GLsizei int width, @GLsizei int height, @GLsizei int depth,
	                                  @GLenum int format, @GLsizei int imageSize,
	                                  @Check @Const @GLvoid ByteBuffer data);

	void glFramebufferTexture3DOES(@GLenum int target, @GLenum int attachment, @GLenum int textarget, @GLuint int texture, int level, int zoffset);

}