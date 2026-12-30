

package org.polyfrost.defrost.launchwrapper;

import jdk.internal.loader.URLClassPath;

import java.net.URL;
import java.security.AccessControlContext;

/**
 * @since 0.0.1
 */
public class InterlinkedUCPJ9 extends URLClassPath {
    public InterlinkedUCPJ9(URL[] urls, AccessControlContext acc) {
        super(urls, acc);
    }
}
