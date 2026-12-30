
package org.spongepowered.asm.mixin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotation used to decorate items you might wish to examine after mixin
 * application.
 */
@Target({ ElementType.TYPE, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Debug {
    
    /**
     * Only applicable for classes, use this to decorate mixins that you wish
     * to export even if <tt>mixin.debug.export</tt> is not enabled. This is
     * useful if you wish to export only the target of the mixin you are working
     * on without enabling export globally.
     * 
     * <p>Note that if <tt>mixin.debug.export</tt> is <b>not</b> <tt>true</tt>
     * then the decompiler is <em>not</em> initialised (even if present on the
     * classpath) and thus you must set <tt>mixin.debug.export.decompile</tt> to
     * <tt>true</tt> in order to have force-exported classes decompiled.</p>
     * 
     * @return whether to export the decorated target class
     */
    public boolean export() default false;

    /**
     * Print the method bytecode to the console after mixin application. This
     * setting is only used if the <tt>mixin.debug.verbose</tt> option is
     * enabled.
     * 
     * @return whether to print the class or method to the console.
     */
    public boolean print() default false;
    
}
