

package org.polyfrost.defrost.kickstart;

import java.net.URL;
import java.net.URLClassLoader;

/**
 * "Stub" of a JVM platform Application ClassLoader, which is the first ClassLoader used for application loading.
 * <p>
 * This is used to provide a base to load Defrost on, as many mods tend to assume they're running under Java 8,
 * where the AppClassLoader as an {@link URLClassLoader}, which is simply not the case on modern java versions.
 *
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
