

package jdk.internal.loader;

import java.net.URL;
import java.net.URLStreamHandlerFactory;
import java.security.AccessControlContext;

/**
 * Stub for Java 9+ URLClassPath.
 * <p>
 * Note that only two of the constructors are implemented, since the third one got removed in Java 9.
 *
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
