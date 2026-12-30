
package org.lwjgl.test.mapped;

import org.lwjgl.util.mapped.MappedField;
import org.lwjgl.util.mapped.MappedObject;

import java.nio.ByteBuffer;

/** */
public class MappedSomething extends MappedObject {

	@MappedField(byteOffset = 0)
	public int used;

	@MappedField(byteLength = 64 - 4) // optional byteOffset
	public ByteBuffer data;

	@MappedField(byteOffset = 12) // inside data
	public int shared;

	@Override
	public String toString() {
		return "MappedSomething[" + used + "]";
	}

}