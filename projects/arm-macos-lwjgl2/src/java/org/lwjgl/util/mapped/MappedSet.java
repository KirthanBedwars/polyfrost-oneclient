
package org.lwjgl.util.mapped;

/**
 * Factory for mapped sets. A mapped set can be used as a Structure of Arrays by
 * linking together the view of two or more mapped objects. Changing the view
 * of the mapped set, changes the corresponding view of all the mapped objects in
 * the set.
 */
public class MappedSet {

	/**
	 * Creates a <code>MappedSet</code> by linking the specified <code>MappedObject</code>s.
	 *
	 * @return the mapped set.
	 */
	public static MappedSet2 create(MappedObject a, MappedObject b) {
		return new MappedSet2(a, b);
	}

	/**
	 * Creates a <code>MappedSet</code> by linking the specified <code>MappedObject</code>s.
	 *
	 * @return the mapped set.
	 */
	public static MappedSet3 create(MappedObject a, MappedObject b, MappedObject c) {
		return new MappedSet3(a, b, c);
	}

	/**
	 * Creates a <code>MappedSet</code> by linking the specified <code>MappedObject</code>s.
	 *
	 * @return the mapped set.
	 */
	public static MappedSet4 create(MappedObject a, MappedObject b, MappedObject c, MappedObject d) {
		return new MappedSet4(a, b, c, d);
	}

}