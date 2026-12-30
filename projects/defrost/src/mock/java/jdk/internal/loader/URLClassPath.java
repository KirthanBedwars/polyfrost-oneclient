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

package jdk.internal.loader;

import java.net.URL;
import java.net.URLStreamHandlerFactory;
import java.security.AccessControlContext;

/**
 * Stub for Java 9+ URLClassPath.
 * <p>
 * Note that only two of the constructors are implemented, since the third one got removed in Java 9.
 *
 * @author xtrm
 * @since 0.0.1
 */
public class URLClassPath extends sun.misc.URLClassPath {
    public URLClassPath(URL[] urls, URLStreamHandlerFactory factory, AccessControlContext acc) {
        super(urls, factory, acc);
    }

    public URLClassPath(URL[] urls, AccessControlContext acc) {
        super(urls, acc);
    }
}
