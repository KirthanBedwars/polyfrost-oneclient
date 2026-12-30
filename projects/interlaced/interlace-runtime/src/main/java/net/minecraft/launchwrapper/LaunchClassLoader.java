package net.minecraft.launchwrapper;

import java.net.URL;
import java.net.URLClassLoader;
import java.util.*;

import static org.polyfrost.interlace.runtime.InterlacedHelper.unimplemented;

public class LaunchClassLoader extends URLClassLoader {
    public static final int BUFFER_SIZE = 1 << 12;
    private final List<URL> sources;

    public LaunchClassLoader(URL[] urls) {
        super(new URL[0]);
        this.sources = new ArrayList<>(Arrays.asList(urls));
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve) {
        unimplemented();
        return null;
    }

    @Override
    protected Class<?> findClass(String name) {
        unimplemented();
        return null;
    }

    public void registerTransformer(String transformerClassName) {
        unimplemented();
    }


    public List<IClassTransformer> getTransformers() {
        return Collections.emptyList();
    }

    public void addClassLoaderExclusion(String toExclude) {
        unimplemented();
    }

    public void addTransformerExclusion(String toExclude) {
        unimplemented();
    }

    public byte[] getClassBytes(String name) {
        unimplemented();
        return new byte[0];
    }

    public void clearNegativeEntries(Set<String> entriesToClear) {
        unimplemented();
    }

    @Override
    public void addURL(URL url) {
        super.addURL(url);
        this.sources.add(url);
    }

    public List<URL> getSources() {
        return this.sources;
    }
}
