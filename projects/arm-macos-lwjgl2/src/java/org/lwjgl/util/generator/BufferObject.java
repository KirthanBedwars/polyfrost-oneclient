
package org.lwjgl.util.generator;

/**
 *
 * This annotation implies that a Buffer parameter can be an
 * integer VBO/PBO offset.
 *
 * @version $Revision$
 * $Id$
 */

import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.PARAMETER)
public @interface BufferObject {
	BufferKind value();
}
