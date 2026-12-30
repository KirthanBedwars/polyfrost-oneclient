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
 * @author xtrm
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