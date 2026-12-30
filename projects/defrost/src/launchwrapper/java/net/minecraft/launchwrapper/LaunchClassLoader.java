

package net.minecraft.launchwrapper;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Set;

/**
 * Bridge LaunchWrapper API.
 * <p>
 * An abstract interface that provides the API from LegacyLauncher's LaunchClassLoader.
 *
 * @see <a href="https://github.com/Mojang/LegacyLauncher/blob/master/src/main/java/net/minecraft/launchwrapper/LaunchClassLoader.java">Mojang/LegacyLauncher</a>
 *
 * @since 0.0.1
 */
public interface LaunchClassLoader {
    int BUFFER_SIZE = 1 << 12;

    void registerTransformer(String transformerClassName);

    Class<?> findClass(String name) throws ClassNotFoundException;

    void addURL(URL url);

    List<URL> getSources();

    List<IClassTransformer> getTransformers();

    void addClassLoaderExclusion(String toExclude);

    void addTransformerExclusion(String toExclude);

    byte[] getClassBytes(String name) throws IOException;

    void clearNegativeEntries(Set<String> entriesToClear);
}