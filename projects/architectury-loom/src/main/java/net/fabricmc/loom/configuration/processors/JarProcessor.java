

package net.fabricmc.loom.configuration.processors;

import java.io.File;

@Deprecated()
public interface JarProcessor {
	/**
	 * Returns a unique ID for this jar processor, containing all configuration details.
	 *
	 * <p>If the jar processor implementation class supports creating multiple jar processors with different effects,
	 * the needed configuration should also be included in this ID. Example: {@code path.to.MyJarProcessor#someOption}.
	 *
	 * @return the unique ID of this jar processor
	 */
	String getId();

	void setup();

	/**
	 * Currently this is a destructive process that replaces the existing jar.
	 */
	void process(File file);
}
