

package net.fabricmc.loom.util;

/**
 * An exception that occurs when processing obfuscation mappings.
 *
 */
public class MappingException extends RuntimeException {
	public MappingException(String message) {
		super(message);
	}
}
