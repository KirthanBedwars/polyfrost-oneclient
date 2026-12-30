
package org.lwjgl.util.generator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/**
 * Functions marked with <code>@Extern</code> will not be declared as <code>static</code> in the C implementation.
 * This allows other source files to call them.
 *
 */
@Target(ElementType.METHOD)
public @interface Extern {

}