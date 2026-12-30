

package net.fabricmc.loom.util.kotlin;

import java.net.URL;
import java.net.URLClassLoader;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import net.fabricmc.loom.LoomGradlePlugin;
import net.fabricmc.loom.kotlin.remapping.KotlinMetadataTinyRemapperExtensionImpl;

/**
 * Used to run the Kotlin remapper with a specific version of Kotlin that may not match the kotlin version included with gradle.
 */
public class KotlinRemapperClassloader extends URLClassLoader {
	// Packages that should be loaded from the gradle plugin classloader.
	private static final List<String> PARENT_PACKAGES = List.of(
			"net.fabricmc.tinyremapper",
			"net.fabricmc.loom.util.kotlin",
			"org.objectweb.asm",
			"org.slf4j"
	);

	private KotlinRemapperClassloader(URL[] urls) {
		super(urls, null);
	}

	@Override
	protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
		if (PARENT_PACKAGES.stream().anyMatch(name::startsWith)) {
			return LoomGradlePlugin.class.getClassLoader().loadClass(name);
		}

		return super.loadClass(name, resolve);
	}

	public static KotlinRemapperClassloader create(KotlinClasspath classpathProvider) {
		// Include the libraries that are not on the kotlin classpath.
		final Stream<URL> loomUrls = getClassUrls(
				KotlinMetadataTinyRemapperExtensionImpl.class // Loom (Kotlin)
		);

		final URL[] urls = Stream.concat(
				loomUrls,
				classpathProvider.classpath().stream()
		).toArray(URL[]::new);

		return new KotlinRemapperClassloader(urls);
	}

	private static Stream<URL> getClassUrls(Class<?>... classes) {
		return Arrays.stream(classes).map(klass -> klass.getProtectionDomain().getCodeSource().getLocation());
	}

	/**
	 * Load the {@link KotlinMetadataTinyRemapperExtensionImpl} class on the new classloader.
	 */
	public KotlinMetadataTinyRemapperExtension getTinyRemapperExtension() {
		try {
			Class<?> klass = this.loadClass(KotlinMetadataTinyRemapperExtensionImpl.class.getCanonicalName());
			return (KotlinMetadataTinyRemapperExtension) klass.getField("INSTANCE").get(null);
		} catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
			throw new RuntimeException("Failed to create instance", e);
		}
	}
}
