

package net.fabricmc.loom.util.kotlin;

import java.net.URL;
import java.util.Set;

public interface KotlinClasspath {
	String version();

	Set<URL> classpath();
}
