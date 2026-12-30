
package org.spongepowered.asm.util.asm;

import java.lang.annotation.Annotation;

/**
 * Interface for objects which can be annotated since main classes may need to
 * read info from mirror annotations in the AP
 */
public interface IAnnotatedElement {

    /**
     * Get annotation from element
     * 
     * @param annotationClass Annotation class to retrieve
     * @return annotation handle
     */
    public abstract IAnnotationHandle getAnnotation(Class<? extends Annotation> annotationClass);

}
