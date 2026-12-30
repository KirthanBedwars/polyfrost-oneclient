
package org.lwjgl.util;

import java.nio.ByteBuffer;

/**
 * Readonly interface for Colors
 * @version $Revision$
 * $Id$
 */
public interface ReadableColor {

	/**
	 * Return the red component (0..255)
	 * @return int
	 */
	int getRed();

	/**
	 * Return the red component (0..255)
	 * @return int
	 */
	int getGreen();

	/**
	 * Return the red component (0..255)
	 * @return int
	 */
	int getBlue();

	/**
	 * Return the red component (0..255)
	 * @return int
	 */
	int getAlpha();

	/**
	 * Return the red component
	 * @return int
	 */
	byte getRedByte();

	/**
	 * Return the red component
	 * @return int
	 */
	byte getGreenByte();

	/**
	 * Return the red component
	 * @return int
	 */
	byte getBlueByte();

	/**
	 * Return the red component
	 * @return int
	 */
	byte getAlphaByte();

	/**
	 * Write the RGBA color directly out to a ByteBuffer
	 * @param dest the buffer to write to
	 */
	void writeRGBA(ByteBuffer dest);

	/**
	 * Write the RGB color directly out to a ByteBuffer
	 * @param dest the buffer to write to
	 */
	void writeRGB(ByteBuffer dest);

	/**
	 * Write the ABGR color directly out to a ByteBuffer
	 * @param dest the buffer to write to
	 */
	void writeABGR(ByteBuffer dest);

	/**
	 * Write the BGR color directly out to a ByteBuffer
	 * @param dest the buffer to write to
	 */
	void writeBGR(ByteBuffer dest);

	/**
	 * Write the BGRA color directly out to a ByteBuffer
	 * @param dest the buffer to write to
	 */
	void writeBGRA(ByteBuffer dest);

	/**
	 * Write the ARGB color directly out to a ByteBuffer
	 * @param dest the buffer to write to
	 */
	void writeARGB(ByteBuffer dest);

	/*
	 * Some standard colors
	 */
	ReadableColor RED = new Color(255, 0, 0);
	ReadableColor ORANGE = new Color(255, 128, 0);
	ReadableColor YELLOW = new Color(255, 255, 0);
	ReadableColor GREEN = new Color(0, 255, 0);
	ReadableColor CYAN = new Color(0, 255, 255);
	ReadableColor BLUE = new Color(0, 0, 255);
	ReadableColor PURPLE = new Color(255, 0, 255);
	ReadableColor WHITE = new Color(255, 255, 255);
	ReadableColor BLACK = new Color(0, 0, 0);
	ReadableColor LTGREY = new Color(192, 192, 192);
	ReadableColor DKGREY = new Color(64, 64, 64);
	ReadableColor GREY = new Color(128, 128, 128);



}
