
package org.spongepowered.asm.mixin.struct;

import java.util.Locale;

import javax.tools.Diagnostic.Kind;

import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.MixinEnvironment.Option;
import org.spongepowered.asm.mixin.injection.IInjectionPointContext;
import org.spongepowered.asm.mixin.injection.selectors.ISelectorContext;
import org.spongepowered.asm.mixin.refmap.IMixinContext;
import org.spongepowered.asm.mixin.refmap.IReferenceMapper;
import org.spongepowered.asm.util.Annotations;
import org.spongepowered.asm.util.asm.IAnnotationHandle;
import org.spongepowered.asm.util.logging.MessageRouter;

/**
 * Data bundle for an annotated method in a mixin
 */
public class AnnotatedMethodInfo implements IInjectionPointContext {

    /**
     * Mixin context
     */
    private final IMixinContext context;
    
    /**
     * Annotated method
     */
    protected final MethodNode method;

    /**
     * Annotation on the method
     */
    protected final AnnotationNode annotation;
    
    public AnnotatedMethodInfo(IMixinContext mixin, MethodNode method, AnnotationNode annotation) {
        this.context = mixin;
        this.method = method;
        this.annotation = annotation;
    }
    
    @Override
    public String remap(String reference) {
        if (this.context != null) {
            IReferenceMapper referenceMapper = this.context.getReferenceMapper();
            return referenceMapper != null ? referenceMapper.remap(this.context.getClassRef(), reference) : reference;
        }
        return reference;
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ISelectorContext
     *      #getParent()
     */
    @Override
    public ISelectorContext getParent() {
        return null;
    }

    /**
     * Get the mixin target context for this annotated method
     * 
     * @return the target context
     */
    @Override
    public final IMixinContext getMixin() {
        return this.context;
    }

    /**
     * Get method being called
     * 
     * @return injector method
     */
    @Override
    public final MethodNode getMethod() {
        return this.method;
    }
    
    /**
     * Get the original name of the method, if available
     */
    public String getMethodName() {
        return this.method.name;
    }
    
    /**
     * Get the primary annotation which makes this method special 
     */
    @Override
    public AnnotationNode getAnnotationNode() {
        return this.annotation;
    }

    /**
     * Get the primary annotation which makes this method special
     *  
     * @return The primary method annotation
     */
    @Override
    public final IAnnotationHandle getAnnotation() {
        return Annotations.handleOf(this.annotation);
    }
    
    /**
     * Get the annotation context for selectors operating in the context of this
     * method.
     *  
     * @return The selector context annotation
     */
    @Override
    public IAnnotationHandle getSelectorAnnotation() {
        return Annotations.handleOf(this.annotation);
    }
    
    /**
     * Get the selector coordinate for this method
     *  
     * @return The selector context annotation
     */
    @Override
    public String getSelectorCoordinate(boolean leaf) {
        return leaf ? "method" : this.getMethodName().toLowerCase(Locale.ROOT);
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.IInjectionPointContext
     *      #addMessage(java.lang.String, java.lang.Object[])
     */
    @Override
    public void addMessage(String format, Object... args) {
        if (this.context.getOption(Option.DEBUG_VERBOSE)) {
            MessageRouter.getMessager().printMessage(Kind.WARNING, String.format(format, args));
        }
    }

}
