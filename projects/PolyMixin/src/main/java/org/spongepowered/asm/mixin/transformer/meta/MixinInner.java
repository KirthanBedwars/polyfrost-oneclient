
package org.spongepowered.asm.mixin.transformer.meta;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Decoration annotation used by the mixin inner class generator to mark inner
 * classes which have been generated from an existing inner class in a mixin 
 */
@Target({ /* No targets allowed */ })
@Retention(RetentionPolicy.CLASS)
public @interface MixinInner {

    /**
     * The mixin which owns the original inner class
     */
    public String mixin();
    
    /**
     * The original name of the inner class
     */
    public String name();
    
}
