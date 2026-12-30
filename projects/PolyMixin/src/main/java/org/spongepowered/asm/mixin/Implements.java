
package org.spongepowered.asm.mixin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Pseudo-implements decorator for Mixins with conflicting methods in a
 * superclass to soft-implement an interface.
 * 
 * <p>See <a target="_top"
 * href="https://github.com/SpongePowered/Mixin/wiki/Introduction-to-Mixins -
 * Resolving-Method-Signature-Conflicts">Introduction to Mixins - Resolving
 * Method Signature Conflicts</a> for details on soft implementation of
 * interfaces.</p>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.CLASS)
public @interface Implements {
    
    /**
     * Interfaces implemented, see javadoc in {@link Interface}
     * 
     * @return list of interfaces to implement
     */
    public Interface[] value();

}
