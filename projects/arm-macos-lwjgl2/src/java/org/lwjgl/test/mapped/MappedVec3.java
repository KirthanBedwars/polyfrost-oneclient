
package org.lwjgl.test.mapped;

import org.lwjgl.util.mapped.MappedObject;

/** */
public class MappedVec3 extends MappedObject {

	public float x;

	public float y;

	public float z;

	@Override
	public String toString() {
		return "[" + x + "," + y + "," + z + "]";
	}

}