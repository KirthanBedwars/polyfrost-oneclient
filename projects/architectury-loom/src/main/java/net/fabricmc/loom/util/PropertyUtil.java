

package net.fabricmc.loom.util;

import org.gradle.api.provider.HasConfigurableValue;
import org.gradle.api.provider.Provider;

/**
 * Working with properties.
 */
public final class PropertyUtil {
	/**
	 * Gets a property and finalizes its value.
	 *
	 * @param property the property
	 * @param <T> the value type
	 * @return the current property value
	 */
	public static <T, P extends Provider<T> & HasConfigurableValue> T getAndFinalize(P property) {
		property.finalizeValue();
		return property.get();
	}
}
