
package org.lwjgl.util.generator;

/**
 * Extension templates marked with <code>@Private</code> will result in classes without the <code>public</code> keyword.
 *
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.METHOD})
public @interface Private {

}