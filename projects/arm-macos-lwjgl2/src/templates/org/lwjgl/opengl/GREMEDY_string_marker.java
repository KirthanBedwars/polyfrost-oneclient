
package org.lwjgl.opengl;

import org.lwjgl.util.generator.*;
import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.opengl.GLsizei;

import java.nio.ByteBuffer;

public interface GREMEDY_string_marker {

	void glStringMarkerGREMEDY(@AutoSize("string") @GLsizei int len, @Const ByteBuffer string);

	@Alternate("glStringMarkerGREMEDY")
	void glStringMarkerGREMEDY(@Constant("string.length()") @GLsizei int len, CharSequence string);

}