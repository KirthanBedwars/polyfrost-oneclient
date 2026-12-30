
package org.spongepowered.asm.mixin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Use in conjunction with {@link Final} or {@link Accessor} to indicate that
 * whilst a target field is final in the target class, mutation within the mixin
 * is intentional.
 * 
 * <p>Applying this annotation has the effect of removing the <tt>final</tt>
 * modifier from the target field in order to avoid illegal access errors when a
 * shadow visible outside the mixin class (eg. to derived or package-local
 * mixins) is mutated. It also permits the mutation on Java runtimes which also
 * check for mutation of <tt>private</tt> final variables (JRE 9 and later).</p>
 */
@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Mutable {

}
