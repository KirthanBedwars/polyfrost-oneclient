
package org.lwjgl.test.mapped;

import org.lwjgl.util.mapped.MappedObject;

/** */
public class MappedFloat extends MappedObject {

	public MappedFloat() {
		this.test();
	}

	public float value;

	public void test() {
		this.value = 4;
	}

	@Override
	public String toString() {
		return "MappedFloat[" + value + "]";
	}

}