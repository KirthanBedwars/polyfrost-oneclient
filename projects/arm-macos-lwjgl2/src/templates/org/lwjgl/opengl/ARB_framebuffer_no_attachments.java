
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.IntBuffer;

@Dependent
@Extension(postfix = "")
public interface ARB_framebuffer_no_attachments {

	/**
	 * Accepted by the &lt;pname&gt; parameter of FramebufferParameteri,
	 * GetFramebufferParameteriv, NamedFramebufferParameteriEXT, and
	 * GetNamedFramebufferParameterivEXT:
	 */
	int GL_FRAMEBUFFER_DEFAULT_WIDTH                  = 0x9310,
		GL_FRAMEBUFFER_DEFAULT_HEIGHT                 = 0x9311,
		GL_FRAMEBUFFER_DEFAULT_LAYERS                 = 0x9312,
		GL_FRAMEBUFFER_DEFAULT_SAMPLES                = 0x9313,
		GL_FRAMEBUFFER_DEFAULT_FIXED_SAMPLE_LOCATIONS = 0x9314;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetIntegerv, GetBooleanv,
	 * GetInteger64v, GetFloatv, and GetDoublev:
	 */
	int GL_MAX_FRAMEBUFFER_WIDTH   = 0x9315,
		GL_MAX_FRAMEBUFFER_HEIGHT  = 0x9316,
		GL_MAX_FRAMEBUFFER_LAYERS  = 0x9317,
		GL_MAX_FRAMEBUFFER_SAMPLES = 0x9318;

	@Reuse("GL43")
	void glFramebufferParameteri(@GLenum int target, @GLenum int pname, int param);

	@Reuse("GL43")
	@StripPostfix("params")
	void glGetFramebufferParameteriv(@GLenum int target, @GLenum int pname, @OutParameter @Check("1") IntBuffer params);

	@Reuse("GL43")
	@Alternate("glGetFramebufferParameteriv")
	@GLreturn("params")
	@StripPostfix(value = "params", hasPostfix = false)
	void glGetFramebufferParameteriv2(@GLenum int target, @GLenum int pname, @OutParameter IntBuffer params);

	@Dependent("GL_EXT_direct_state_access")
	void glNamedFramebufferParameteriEXT(@GLuint int framebuffer, @GLenum int pname,
	                                     int param);

	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "params", extension = "EXT")
	void glGetNamedFramebufferParameterivEXT(@GLuint int framebuffer, @GLenum int pname,
	                                         @OutParameter @Check("1") IntBuffer params);

	@Alternate("glGetNamedFramebufferParameterivEXT")
	@GLreturn("params")
	@Dependent("GL_EXT_direct_state_access")
	@StripPostfix(value = "params", extension = "EXT")
	void glGetNamedFramebufferParameterivEXT2(@GLuint int framebuffer, @GLenum int pname,
	                                          @OutParameter IntBuffer params);

}