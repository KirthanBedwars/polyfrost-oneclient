
package org.spongepowered.asm.mixin.injection;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * This annotation can be used on any injector callback to define a value for
 * total required injections across multiple callbacks. Much like
 * {@link Inject#require()} it can be used to treat an injection failure as a
 * critical error, however the <tt>require</tt> value specified applies to all
 * injectors in the group. This can be used, for example, for 'surrogate'
 * injectors where multiple injectors exist but only one is expected to succeed.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.CLASS)
public @interface Group {

    /**
     * The name of the injector group, any string
     * 
     * @return group name
     */
    public String name() default "";
    
    /**
     * Minimum required injections for this injector group
     * 
     * @return required min value 
     */
    public int min() default -1;
    
    /**
     * Maximum allowed injections for this injector group
     * 
     * @return allowed max value 
     */
    public int max() default -1;
    
}
