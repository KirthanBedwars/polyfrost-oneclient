

package org.polyfrost.defrost.launchwrapper;

import sun.misc.URLClassPath;

import java.net.URL;
import java.security.AccessControlContext;

/**
 * @since 0.0.1
 */
public class InterlinkedUCPJ8 extends URLClassPath {
    public InterlinkedUCPJ8(URL[] urls, AccessControlContext acc) {
        super(urls, acc);
    }
}
