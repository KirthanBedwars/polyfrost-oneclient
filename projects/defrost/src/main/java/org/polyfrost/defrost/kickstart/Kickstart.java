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

import dev.xdark.deencapsulation.Deencapsulation;
import jdk.internal.loader.BuiltinClassLoader;
import jdk.internal.loader.ClassLoaders;
import jdk.internal.loader.URLClassPath;

import java.lang.reflect.Field;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/**
 * A main class that acts as a fixup for Defrost and Java 9+ JVMs.
 * <p>
 * Programs launched on Java 8 usually assume that the application classloader is an instance of
 * {@link URLClassLoader}, which is not the case on Java 9+ JVMs. This class ensures that the application
 * classloader is an instance of {@link URLClassLoader} by wrapping it if necessary via {@link KickstartClassLoader},
 * and then delegates to the actual main class.
 *
 * @see KickstartClassLoader
 *
 * @author xtrm
 * @since 0.0.1
 */
public class Kickstart {
    private static final Boolean DEFROST_DEENCAPSULATE_PREVENT =
            Boolean.getBoolean("defrost.deencapsulate.prevent");
    private static final Boolean DEFROST_DEENCAPSULATE_TRACE =
            Boolean.getBoolean("defrost.deencapsulate.trace");
    private static final String DEFROST_MAIN_CLASS =
            "org.polyfrost.defrost.Initializer";
    private static final AtomicBoolean INITIALIZED = new AtomicBoolean(false);

    public static synchronized void main(String[] args) {
        if (INITIALIZED.getAndSet(true)) {
            throw new UnsupportedOperationException("Kickstart already initialized, relaunching is not supported.");
        }

        Thread currentThread = Thread.currentThread();

        if (!(Kickstart.class.getClassLoader() instanceof URLClassLoader)) {
            int version = getJavaVersion();
            if (version > 8) {
                if (DEFROST_DEENCAPSULATE_PREVENT) {
                    System.out.println("Deencapsulation was manually disabled, skipping");
                } else {
                    try {
                        Deencapsulation.deencapsulate(Kickstart.class);
                        Deencapsulation.deencapsulate(Class.class);
                        Deencapsulation.deencapsulate(ClassLoaders.class);
                    } catch (LinkageError linkageError) {
                        System.err.println("Failed to deencapsulate, assuming not running on Jigsaw");
                        if (DEFROST_DEENCAPSULATE_TRACE) {
                            //noinspection CallToPrintStackTrace
                            linkageError.printStackTrace();
                        }
                    } catch (Throwable throwable) {
                        throw new RuntimeException("Failed to deencapsulate", throwable);
                    }
                }
            }
            KickstartClassLoader classLoader = new KickstartClassLoader(findClasspath());
            currentThread.setContextClassLoader(classLoader);
        }

        ClassLoader classLoader = currentThread.getContextClassLoader();
        try {
            Class<?> main = Class.forName(DEFROST_MAIN_CLASS, true, classLoader);
            main.getMethod("init", String[].class).invoke(null, (Object) args);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to load LaunchWrapper", e);
        }
    }

    private static URL[] findClasspath() {
        String classpath = System.getProperty("java.class.path");
        if (classpath != null) {
            String[] paths = classpath.split(Pattern.quote(System.getProperty("path.separator", ":")));
            URL[] urls = new URL[paths.length];
            for (int i = 0; i < paths.length; i++) {
                try {
                    urls[i] = Paths.get(paths[i]).toUri().toURL();
                } catch (MalformedURLException e) {
                    throw new RuntimeException("Invalid URL while parsing application classpath", e);
                }
            }
            return urls;
        } else {
            try {
                BuiltinClassLoader appClassLoader = (BuiltinClassLoader) ClassLoaders.appClassLoader();
                //noinspection JavaReflectionMemberAccess
                Field ucpField = BuiltinClassLoader.class.getDeclaredField("ucp");
                ucpField.setAccessible(true);
                URLClassPath ucp = (URLClassPath) ucpField.get(appClassLoader);
                return ucp.getURLs();
            } catch (Throwable throwable) {
                throw new RuntimeException("Failed to find application classpath (Jigsaw)", throwable);
            }
        }
    }

    private static int getJavaVersion() {
        String version = System.getProperty("java.version");
        if (version == null) {
            version = System.getProperty("java.runtime.version");
            if (version == null) {
                version = System.getProperty("java.vm.version");
                if (version == null) {
                    throw new IllegalStateException("Could not determine Java version");
                }
            }
        }
        int underscore = version.indexOf('_');
        if (underscore != -1) {
            version = version.substring(0, underscore);
        }
        int dot = version.indexOf('.');
        if (dot == -1) {
            return Integer.parseInt(version);
        }
        if (dot > 1) {
            return Integer.parseInt(version.substring(0, dot));
        }
        int secondDot = version.indexOf('.', dot + 1);
        if (secondDot == -1) {
            return Integer.parseInt(version.substring(dot + 1));
        }
        return Integer.parseInt(version.substring(dot + 1, secondDot));
    }
}
