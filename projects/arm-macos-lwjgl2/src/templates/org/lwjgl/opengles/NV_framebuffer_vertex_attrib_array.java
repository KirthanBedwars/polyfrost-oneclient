
package org.lwjgl.opengles;

import org.lwjgl.util.generator.opengl.*;

public interface NV_framebuffer_vertex_attrib_array {

	int GL_FRAMEBUFFER_ATTACHABLE_NV                                = 0x852A,
		GL_VERTEX_ATTRIB_ARRAY_NV                                   = 0x852B,
		GL_FRAMEBUFFER_ATTACHMENT_VERTEX_ATTRIB_ARRAY_SIZE_NV       = 0x852C,
		GL_FRAMEBUFFER_ATTACHMENT_VERTEX_ATTRIB_ARRAY_TYPE_NV       = 0x852D,
		GL_FRAMEBUFFER_ATTACHMENT_VERTEX_ATTRIB_ARRAY_NORMALIZED_NV = 0x852E,
		GL_FRAMEBUFFER_ATTACHMENT_VERTEX_ATTRIB_ARRAY_OFFSET_NV     = 0x852F,
		GL_FRAMEBUFFER_ATTACHMENT_VERTEX_ATTRIB_ARRAY_WIDTH_NV      = 0x8530,
		GL_FRAMEBUFFER_ATTACHMENT_VERTEX_ATTRIB_ARRAY_STRIDE_NV     = 0x8531,
		GL_FRAMEBUFFER_ATTACHMENT_VERTEX_ATTRIB_ARRAY_HEIGHT_NV     = 0x8532;

	void glFramebufferVertexAttribArrayNV(@GLenum int target, @GLenum int attachment,
	                                      @GLenum int buffertarget, @GLuint int bufferobject,
	                                      @GLint int size, @GLenum int type, @GLboolean boolean normalized, @GLintptr long offset,
	                                      @GLsizeiptr long width, @GLsizeiptr long height, @GLsizei int stride);

}