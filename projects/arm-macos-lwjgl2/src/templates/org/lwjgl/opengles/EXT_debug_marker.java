
package org.lwjgl.opengles;

import org.lwjgl.util.generator.Alternate;
import org.lwjgl.util.generator.AutoSize;
import org.lwjgl.util.generator.Const;
import org.lwjgl.util.generator.Constant;
import org.lwjgl.util.generator.opengl.GLchar;
import org.lwjgl.util.generator.opengl.GLsizei;

import java.nio.ByteBuffer;

public interface EXT_debug_marker {

	void glInsertEventMarkerEXT(@AutoSize("marker") @GLsizei int length, @Const @GLchar ByteBuffer marker);

	@Alternate("glInsertEventMarkerEXT")
	void glInsertEventMarkerEXT(@Constant("marker.length()") @GLsizei int length, CharSequence marker);

	void glPushGroupMarkerEXT(@AutoSize("marker") @GLsizei int length, @Const @GLchar ByteBuffer marker);

	@Alternate("glPushGroupMarkerEXT")
	void glPushGroupMarkerEXT(@Constant("marker.length()") @GLsizei int length, CharSequence marker);

	void glPopGroupMarkerEXT();

}