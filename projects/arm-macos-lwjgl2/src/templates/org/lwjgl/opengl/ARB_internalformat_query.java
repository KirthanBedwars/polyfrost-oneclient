
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLsizei;

import java.nio.IntBuffer;

@Extension(postfix = "")
public interface ARB_internalformat_query {

	/** Accepted by the &lt;pname&gt; parameter of GetInternalformativ: */
	int GL_NUM_SAMPLE_COUNTS = 0x9380;

	@StripPostfix("params")
	@Reuse("GL42")
	void glGetInternalformativ(@GLenum int target, @GLenum int internalformat,
	                           @GLenum int pname, @AutoSize("params") @GLsizei int bufSize, @OutParameter IntBuffer params);

	@Alternate("glGetInternalformativ")
	@StripPostfix("params")
	@GLreturn("params")
	@Reuse("GL42")
	void glGetInternalformativ2(@GLenum int target, @GLenum int internalformat,
	                            @GLenum int pname, @Constant("1") @GLsizei int bufSize, @OutParameter IntBuffer params);

}