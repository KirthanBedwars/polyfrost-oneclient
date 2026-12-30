
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.*;

public interface EXT_paletted_texture {

	/**
	 * Accepted by the internalformat parameter of TexImage1D, TexImage2D and
	 * TexImage3DEXT:
	 */
	int GL_COLOR_INDEX1_EXT = 0x80E2;
	int GL_COLOR_INDEX2_EXT = 0x80E3;
	int GL_COLOR_INDEX4_EXT = 0x80E4;
	int GL_COLOR_INDEX8_EXT = 0x80E5;
	int GL_COLOR_INDEX12_EXT = 0x80E6;
	int GL_COLOR_INDEX16_EXT = 0x80E7;

	/**
	 * Accepted by the pname parameter of GetColorTableParameterivEXT and
	 * GetColorTableParameterfvEXT:
	 */
	int GL_COLOR_TABLE_FORMAT_EXT = 0x80D8;
	int GL_COLOR_TABLE_WIDTH_EXT = 0x80D9;
	int GL_COLOR_TABLE_RED_SIZE_EXT = 0x80DA;
	int GL_COLOR_TABLE_GREEN_SIZE_EXT = 0x80DB;
	int GL_COLOR_TABLE_BLUE_SIZE_EXT = 0x80DC;
	int GL_COLOR_TABLE_ALPHA_SIZE_EXT = 0x80DD;
	int GL_COLOR_TABLE_LUMINANCE_SIZE_EXT = 0x80DE;
	int GL_COLOR_TABLE_INTENSITY_SIZE_EXT = 0x80DF;

	/**
	 * Accepted by the value parameter of GetTexLevelParameter{if}v:
	 */
	int GL_TEXTURE_INDEX_SIZE_EXT = 0x80ED;

	void glColorTableEXT(@GLenum int target, @GLenum int internalFormat, @GLsizei int width, @GLenum int format, @GLenum int type,
	                     @Check("GLChecks.calculateImageStorage(data, format, type, width, 1, 1)")
	                     @Const
	                     @GLbyte
	                     @GLshort
	                     @GLint
	                     @GLfloat
	                     @GLdouble Buffer data);

	void glColorSubTableEXT(@GLenum int target, @GLsizei int start, @GLsizei int count, @GLenum int format, @GLenum int type,
	                        @Check("GLChecks.calculateImageStorage(data, format, type, count, 1, 1)")
	                        @Const
	                        @GLbyte
	                        @GLshort
	                        @GLint
	                        @GLfloat
	                        @GLdouble Buffer data);

	void glGetColorTableEXT(@GLenum int target, @GLenum int format, @GLenum int type,
			                @OutParameter
	                        @Check
	                        @GLbyte
	                        @GLshort
	                        @GLint
	                        @GLfloat
	                        @GLdouble Buffer data);

	@StripPostfix("params")
	void glGetColorTableParameterivEXT(@GLenum int target, @GLenum int pname, @OutParameter @Check("4") IntBuffer params);

	@StripPostfix("params")
	void glGetColorTableParameterfvEXT(@GLenum int target, @GLenum int pname, @OutParameter @Check("4") FloatBuffer params);
}
