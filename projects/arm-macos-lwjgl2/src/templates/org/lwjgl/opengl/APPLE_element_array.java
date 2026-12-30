
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.opengl.*;

import java.nio.Buffer;
import java.nio.IntBuffer;

public interface APPLE_element_array {

	/**
	 * Accepted by the &lt;array&gt; parameter of EnableClientState and
	 * DisableClientState and the &lt;value&gt; parameter of IsEnabled:
	 */
	int GL_ELEMENT_ARRAY_APPLE = 0x8768;

	/**
	 * Accepted by the &lt;value&gt; parameter of GetBooleanv, GetIntegerv,
	 * GetFloatv, and GetDoublev:
	 */
	int GL_ELEMENT_ARRAY_TYPE_APPLE = 0x8769;

	/** Accepted by the &lt;pname&gt; parameter of GetPointerv: */
	int GL_ELEMENT_ARRAY_POINTER_APPLE = 0x876A;

	void glElementPointerAPPLE(@AutoType("pointer") @GLenum int type,
	                           @Check
	                           @Const
	                           @GLubyte
	                           @GLushort
	                           @GLuint Buffer pointer);

	void glDrawElementArrayAPPLE(@GLenum int mode, int first, @GLsizei int count);

	void glDrawRangeElementArrayAPPLE(@GLenum int mode, @GLuint int start, @GLuint int end, int first, @GLsizei int count);

	void glMultiDrawElementArrayAPPLE(@GLenum int mode,
	                                  @Const IntBuffer first,
	                                  @Const @Check("first.remaining()") @GLsizei IntBuffer count,
	                                  @AutoSize("first") @GLsizei int primcount);

	void glMultiDrawRangeElementArrayAPPLE(@GLenum int mode, @GLuint int start, @GLuint int end,
	                                       @Const IntBuffer first,
	                                       @Const @Check("first.remaining()") @GLsizei IntBuffer count,
	                                       @AutoSize("first") @GLsizei int primcount);

}