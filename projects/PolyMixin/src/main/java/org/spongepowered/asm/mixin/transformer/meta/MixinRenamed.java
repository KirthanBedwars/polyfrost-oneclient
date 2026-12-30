
package org.spongepowered.asm.mixin.transformer.meta;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <p>Internal use only.</p>
 * 
 * <p>Decoration annotation used by MixinInfo and MixinPreProcessor to mark
 * methods in a mixin which have been renamed prior to being merged.</p>
 */
@Target({ /* No targets allowed */ })
@Retention(RetentionPolicy.RUNTIME)
public @interface MixinRenamed {

    public String originalName();
    
    public boolean isInterfaceMember();
}
