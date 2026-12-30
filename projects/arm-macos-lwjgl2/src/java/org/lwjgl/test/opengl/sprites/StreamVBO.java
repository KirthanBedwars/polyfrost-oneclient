
package org.lwjgl.test.opengl.sprites;

import org.lwjgl.LWJGLUtil;

import java.nio.ByteBuffer;

import static java.lang.Math.*;
import static org.lwjgl.opengl.GL15.*;
import static org.lwjgl.opengl.GL30.*;

/**
 * This class implements VBO orphaning, useful for streaming
 * dynamically generated geometry to the GPU. OpenGL 3.0 or
 * higher is required. See
 * {@url http://www.opengl.org/wiki/Buffer_Object_Streaming}
 * under "Buffer update" for details.
 *
 */
public class StreamVBO {

	private final int  target;
	private final long size;
	private final int  padding;

	private int ID;

	private long cursor;

	public StreamVBO(final int target, final int size) {
		this(target, size, 64);
	}

	public StreamVBO(final int target, final int size, final int padding) {
		this.target = target;
		this.padding = padding;
		this.size = max(pad(size), padding);

		ID = glGenBuffers();

		glBindBuffer(target, ID);
		glBufferData(target, this.size, GL_STREAM_DRAW);
	}

	public int getTarget() {
		return target;
	}

	public int getID() {
		return ID;
	}

	public long getSize() {
		return size;
	}

	public int getPadding() {
		return padding;
	}

	public void bind() {
		glBindBuffer(target, ID);
	}

	public void init(final int offset, final ByteBuffer data) {
		glBufferSubData(target, offset, data);
	}

	public void unmap() {
		glUnmapBuffer(target);
	}

	public void destroy() {
		glBindBuffer(target, 0);
		glDeleteBuffers(ID);
	}

	public void reset() {
		// Orphan current buffer and allocate a new one
		glBufferData(target, size, GL_STREAM_DRAW);
		// Flush
		cursor = 0;
	}

	public ByteBuffer map(final int bytes) {
		return map(bytes, null);
	}

	public ByteBuffer map(final int bytes, final ByteBuffer old_buffer) {
		return doMap(pad(bytes), old_buffer);
	}

	private int pad(int size) {
		final int mod = size % padding;
		if ( mod == 0 )
			return size;

		return size + padding - mod;
	}

	private ByteBuffer doMap(final int bytes, final ByteBuffer old_buffer) {
		if ( LWJGLUtil.CHECKS && size < bytes )
			throw new IllegalArgumentException(Integer.toString(bytes));

		if ( size < cursor + bytes )
			reset();

		final ByteBuffer map = glMapBufferRange(target, cursor, bytes, GL_MAP_WRITE_BIT | GL_MAP_UNSYNCHRONIZED_BIT, old_buffer);
		cursor += bytes;
		return map;
	}

}