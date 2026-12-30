
package org.lwjgl.opengl;

public interface EXT_framebuffer_sRGB {

	/**
	 * Accepted by the &lt;attribList&gt; parameter of glXChooseVisual, and by
	 * the &lt;attrib&gt; parameter of glXGetConfig:
	 */
	int GLX_FRAMEBUFFER_SRGB_CAPABLE_EXT = 0x20B2;

	/**
	 * Accepted by the &lt;piAttributes&gt; parameter of
	 * wglGetPixelFormatAttribivEXT, wglGetPixelFormatAttribfvEXT, and
	 * the &lt;piAttribIList&gt; and &lt;pfAttribIList&gt; of wglChoosePixelFormatEXT:
	 */
	int WGL_FRAMEBUFFER_SRGB_CAPABLE_EXT = 0x20A9;

	/**
	 * Accepted by the &lt;cap&gt; parameter of Enable, Disable, and IsEnabled,
	 * and by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv, GetFloatv,
	 * and GetDoublev:
	 */
	int GL_FRAMEBUFFER_SRGB_EXT = 0x8DB9;

	/**
	 * Accepted by the &lt;pname&gt; parameter of GetBooleanv, GetIntegerv,
	 * GetFloatv, and GetDoublev:
	 */
	int GL_FRAMEBUFFER_SRGB_CAPABLE_EXT = 0x8DBA;

}