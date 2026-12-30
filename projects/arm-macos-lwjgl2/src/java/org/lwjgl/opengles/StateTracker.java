
package org.lwjgl.opengles;

import java.nio.Buffer;
import java.nio.IntBuffer;

import static org.lwjgl.opengles.GLES20.*;
import static org.lwjgl.opengles.GLES30.*;

final class StateTracker {

	private static StateTracker tracker = new StateTracker();

	int elementArrayBuffer;
	int arrayBuffer;
	int pixelPackBuffer;
	int pixelUnpackBuffer;

	Buffer[] glVertexAttribPointer_buffer;

	private final FastIntMap<VAOState> vaoMap = new FastIntMap<VAOState>();

	int vertexArrayObject;

	StateTracker() {
	}

	void init() {
		glVertexAttribPointer_buffer = new Buffer[glGetInteger(GL_MAX_VERTEX_ATTRIBS)];
	}

	static StateTracker getTracker() {
		return tracker;
	}

	static void bindBuffer(int target, int buffer) {
		final StateTracker tracker = getTracker();

		switch ( target ) {
			case GL_ARRAY_BUFFER:
				tracker.arrayBuffer = buffer;
				break;
			case GL_ELEMENT_ARRAY_BUFFER:
				tracker.elementArrayBuffer = buffer;
				break;
			case GL_PIXEL_PACK_BUFFER:
				tracker.pixelPackBuffer = buffer;
				break;
			case GL_PIXEL_UNPACK_BUFFER:
				tracker.pixelUnpackBuffer = buffer;
				break;
		}
	}

	static void bindVAO(final int array) {
		final FastIntMap<VAOState> vaoMap = tracker.vaoMap;
		if ( !vaoMap.containsKey(array) )
			vaoMap.put(array, new VAOState());

		tracker.vertexArrayObject = array;
	}

	static void deleteVAO(final IntBuffer arrays) {
		for ( int i = arrays.position(); i < arrays.limit(); i++ )
			deleteVAO(arrays.get(i));
	}

	static void deleteVAO(final int array) {
		tracker.vaoMap.remove(array);

		if ( tracker.vertexArrayObject == array )
			tracker.vertexArrayObject = 0;
	}

	/**
	 * Simple class to help us track VAO state. Currently
	 * only ELEMENT_ARRAY_BUFFER_BINDING is tracked, since
	 * that's the only state we check from tables 6.6-6.9.
	 */
	private static class VAOState {

		int elementArrayBuffer;

	}

}