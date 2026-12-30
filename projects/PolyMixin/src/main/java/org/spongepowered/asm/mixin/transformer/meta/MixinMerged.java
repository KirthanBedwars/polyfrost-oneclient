
package org.spongepowered.asm.mixin.transformer.meta;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <p><b>For internal use only!</b> Contains small parts. Keep out of reach of
 * children.</p>
 * 
 * <p>Decoration annotation used by the mixin applicator to mark methods in a
 * class which have been added or overwritten by a mixin.</p>
 */
@Target({ /* No targets allowed */ })
@Retention(RetentionPolicy.RUNTIME)
public @interface MixinMerged {
    
    /**
     * Mixin which merged this method
     * 
     * @return mixin name 
     */
    public String mixin();
    
    /**
     * Prioriy of the mixin which merged this method, used to allow mixins with
     * higher priority to overwrite methods already overwritten by those with a
     * lower priority.
     * 
     * @return mixin priority
     */
    public int priority();
    
}
