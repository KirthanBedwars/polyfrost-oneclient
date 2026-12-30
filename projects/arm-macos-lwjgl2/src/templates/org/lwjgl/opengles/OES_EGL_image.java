
package org.lwjgl.opengles;

import org.lwjgl.util.generator.PointerWrapper;
import org.lwjgl.util.generator.opengl.GLenum;

public interface OES_EGL_image {

	void glEGLImageTargetTexture2DOES(@GLenum int target, @PointerWrapper("GLeglImageOES") EGLImageOES image);

	void glEGLImageTargetRenderbufferStorageOES(@GLenum int target, @PointerWrapper("GLeglImageOES") EGLImageOES image);

}