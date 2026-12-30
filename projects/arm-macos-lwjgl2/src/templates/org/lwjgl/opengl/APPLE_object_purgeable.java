
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.opengl.GLenum;
import org.lwjgl.util.generator.opengl.GLreturn;
import org.lwjgl.util.generator.opengl.GLuint;

import java.nio.IntBuffer;

public interface APPLE_object_purgeable {

	/**
	 * Accepted by the &lt;option&gt; parameter of ObjectPurgeable, and returned
	 * by ObjectPurgeable:
	 */
	int GL_RELEASED_APPLE = 0x8A19;
	int GL_VOLATILE_APPLE = 0x8A1A;

	/**
	 * Accepted by the &lt;option&gt; parameters of ObjectUnpurgeable, and
	 * returned by ObjectUnpurgeable:
	 */
	int GL_RETAINED_APPLE = 0x8A1B;
	int GL_UNDEFINED_APPLE = 0x8A1C;

	/** Accepted by the &lt;pname&gt; parameters of GetObjectParameteriv: */
	int GL_PURGEABLE_APPLE = 0x8A1D;

	/**
	 * Accepted by the &lt;objectType&gt; parameters of ObjectPurgeableAPPLE,
	 * ObjectUnpurgeableAPPLE and GetObjectParameteriv:
	 */
	int GL_BUFFER_OBJECT_APPLE = 0x85B3;

	@GLenum
	int glObjectPurgeableAPPLE(@GLenum int objectType, @GLuint int name, @GLenum int option);

	@GLenum
	int glObjectUnpurgeableAPPLE(@GLenum int objectType, @GLuint int name, @GLenum int option);

	@StripPostfix("params")
	void glGetObjectParameterivAPPLE(@GLenum int objectType, @GLuint int name, @GLenum int pname, @OutParameter @Check("1") IntBuffer params);

	@Alternate("glGetObjectParameterivAPPLE")
	@GLreturn("params")
	@StripPostfix(value = "params", hasPostfix = false)
	void glGetObjectParameterivAPPLE2(@GLenum int objectType, @GLuint int name, @GLenum int pname, @OutParameter IntBuffer params);

}