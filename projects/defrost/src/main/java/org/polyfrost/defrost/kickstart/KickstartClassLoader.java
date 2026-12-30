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

package org.polyfrost.defrost.kickstart;

import java.net.URL;
import java.net.URLClassLoader;

/**
 * "Stub" of a JVM platform Application ClassLoader, which is the first ClassLoader used for application loading.
 * <p>
 * This is used to provide a base to load Defrost on, as many mods tend to assume they're running under Java 8,
 * where the AppClassLoader as an {@link URLClassLoader}, which is simply not the case on modern java versions.
 *
 * @author xtrm
 * @since 0.0.1
 */
class KickstartClassLoader extends URLClassLoader {
    public KickstartClassLoader(URL[] urls) {
        super(urls, null);
        System.out.println("Loaded " + urls.length + " urls:");
        for (URL url : urls) {
            System.out.println(" - " + url.toString());
        }
    }
}
