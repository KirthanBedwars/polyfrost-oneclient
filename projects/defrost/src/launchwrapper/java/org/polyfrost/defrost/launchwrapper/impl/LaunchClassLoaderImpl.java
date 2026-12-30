

package org.polyfrost.defrost.launchwrapper.impl;

import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraft.launchwrapper.LaunchClassLoader;
import org.polyfrost.defrost.DefrostLoaderImpl;

import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * @since 0.0.1
 */
public class LaunchClassLoaderImpl extends DefrostLoaderImpl implements LaunchClassLoader {
    @Override
    public void registerTransformer(String transformerClassName) {

    }

    @Override
    public Class<?> findClass(String name) throws ClassNotFoundException {
        return null;
    }

    @Override
    public void addURL(URL url) {

    }

    @Override
    public List<URL> getSources() {
        return Collections.emptyList();
    }

    @Override
    public List<IClassTransformer> getTransformers() {
        return Collections.emptyList();
    }

    @Override
    public void addClassLoaderExclusion(String toExclude) {

    }

    @Override
    public void addTransformerExclusion(String toExclude) {

    }

    @Override
    public byte[] getClassBytes(String name) throws IOException {
        return new byte[0];
    }

    @Override
    public void clearNegativeEntries(Set<String> entriesToClear) {

    }
}
