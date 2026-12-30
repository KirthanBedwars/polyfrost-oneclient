
package org.spongepowered.asm.mixin.injection.selectors;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Decoration interface for dynamic target selectors
 */
public interface ITargetSelectorDynamic extends ITargetSelector {
    
    /**
     * Decoration for subclasses which indicates id used for a specific selector
     * when specified, for example <tt>@MyNamespace:MySelector(argshere)</tt>
     * would specify "MySelector"
     */
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target(ElementType.TYPE)
    public @interface SelectorId {
        
        /**
         * Namespace for this code. Final selectors will be specified as
         * <tt>&lt;namespace&gt;:&lt;id&gt;</tt> in order to avoid overlaps
         * between consumer-provided selectors. If left blank defaults to the 
         * namespace specified in the configuration.
         */
        public String namespace() default "";
        
        /**
         * The string code used to specify the selector selector strings,
         * prefixed with namespace from the annotation or from the declaring
         * configuration.
         */
        public String value();
        
    }
    
    /**
     * Decoration for subclasses which indicates an annotation type from which
     * the selector can be parsed.
     */
    @Retention(RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target(ElementType.TYPE)
    public @interface SelectorAnnotation {
        
        /**
         * Annotation type for the selector
         */
        public Class<? extends Annotation> value();
        
    }

}
