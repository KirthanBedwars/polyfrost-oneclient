

package org.polyfrost.oneconfig.loader.stage0.version;

/**
 * Represents a version of a mod.
 */
public interface Version extends Comparable<Version> {
	/**
	 * Returns the user-friendly representation of this version.
	 */
	String getFriendlyString();

	/**
	 * Parses a version from a string notation.
	 *
	 * @param s the string notation of the version
	 * @return the parsed version
	 */
	static Version parse(String s) throws IllegalArgumentException {
		if (s == null || s.isEmpty()) {
			throw new IllegalArgumentException("Version must be a non-empty string!");
		}

		return new SemanticVersionImpl(s, false);
	}
}
