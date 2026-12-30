/*
 * This file is part of Defrost.
 *
 * Copyright (C) 2024 Polyfrost
 *   <https://polyfrost.org> <https://github.com/Polyfrost>
 *
 *   This program is free software: you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, version 3.
 *
 *   This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Lesser General Public License for more details.
 *
 *   You should have received a copy of the GNU Lesser General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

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
 * @author xtrm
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
