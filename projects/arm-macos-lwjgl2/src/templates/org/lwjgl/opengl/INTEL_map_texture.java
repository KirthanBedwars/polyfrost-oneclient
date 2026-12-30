
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

public interface INTEL_map_texture {

	/** Accepted by the &lt;pname&gt; parameter of TexParameteri, for target TEXTURE_2D */
	int GL_TEXTURE_MEMORY_LAYOUT_INTEL = 0x83FF;

	/**
	 * Accepted by the &lt;params&gt; when &lt;pname&gt; is set to
	 * &lt;TEXTURE_MEMORY_LAYOUT_INTEL&gt;:
	 */
	int GL_LAYOUT_DEFAULT_INTEL           = 0,
		GL_LAYOUT_LINEAR_INTEL            = 1,
		GL_LAYOUT_LINEAR_CPU_CACHED_INTEL = 2;

	/**
	 * The length parameter does not exist in the native API. It used by LWJGL to return a ByteBuffer
	 * with a proper capacity.
	 */
	@CachedResult(isRange = true)
	@GLvoid
	@AutoSize("length")
	ByteBuffer glMapTexture2DINTEL(@GLuint int texture, int level, @Helper(passToNative = true) @GLsizeiptr long length, @GLbitfield int access,
	                               @Check("1") @OutParameter IntBuffer stride, @Check("1") @OutParameter @GLenum IntBuffer layout);

	void glUnmapTexture2DINTEL(@GLuint int texture, int level);

	void glSyncTextureINTEL(@GLuint int texture);

}
