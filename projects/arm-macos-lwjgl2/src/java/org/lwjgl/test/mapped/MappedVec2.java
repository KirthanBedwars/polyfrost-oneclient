
package org.lwjgl.test.mapped;

import org.lwjgl.util.mapped.MappedObject;

/** */
public class MappedVec2 extends MappedObject {

	public float x;

	public float y;

	@Override
	public String toString() {
		return "MappedVec2[" + x + "," + y + "]";
	}

}