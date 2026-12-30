
package org.lwjgl.test.mapped;

import java.nio.ByteBuffer;

/** */
@SuppressWarnings("static-access")
public class MappedObjectTests2 {

	static void testWriteFieldAccess(MappedVec3 vecs) {
		// write access results into a transform-time IllegalAccessException

		System.out.println(vecs.baseAddress); // test read-access

		System.out.println(vecs.viewAddress); // test read-access

		System.out.println(vecs.getAlign()); // test read-access

		System.out.println(MappedVec3.SIZEOF); // test read-access
	}

	static void testFields() {
		ByteBuffer bb = ByteBuffer.allocateDirect(200);
		MappedVec3 vecs = MappedVec3.map(bb);

		testWriteFieldAccess(vecs);

		vecs.x = 13.13f;
		vecs.y = 14.14f;
		vecs.z = 15.15f;

		System.out.println(vecs.viewAddress);

		assert (vecs.x == 13.13f);
		assert (vecs.y == 14.14f);
		assert (vecs.z == 15.15f);

		vecs.view = 0;

		assert (vecs.x == 13.13f);
		assert (vecs.y == 14.14f);
		assert (vecs.z == 15.15f);

		System.out.println(vecs);
		vecs.view = 1;
		System.out.println(vecs);

		assert (vecs.x == 0.0f);
		assert (vecs.y == 0.0f);
		assert (vecs.z == 0.0f);

		// now it becomes weird: offsets and strides

		vecs.view = 1;
		vecs.x = 0.1234f;
		vecs.view = 0;

		// test stride & sizeof
		{
			long a1 = vecs.viewAddress;
			vecs.view = 1;
			long a2 = vecs.viewAddress;
			assert (a2 - a1 == MappedVec3.SIZEOF);
			assert (a2 - a1 == vecs.getSizeof());
			vecs.view = 0;
		}
	}
}