
package org.spongepowered.asm.mixin.injection.struct;

import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.injection.IInjectionPointContext;
import org.spongepowered.asm.util.Annotations;
import org.spongepowered.asm.util.asm.IAnnotationHandle;

/**
 * Specialised SelectorAnnotationContext for injection points
 */
public class InjectionPointAnnotationContext extends SelectorAnnotationContext implements IInjectionPointContext {

    /**
     * Parent context
     */
    private IInjectionPointContext parentContext;

    public InjectionPointAnnotationContext(IInjectionPointContext parent, IAnnotationHandle selectorAnnotation, String selectorCoordinate) {
        super(parent, selectorAnnotation, selectorCoordinate);
        this.parentContext = parent;
    }

    public InjectionPointAnnotationContext(IInjectionPointContext parent, AnnotationNode selectorAnnotation, String selectorCoordinate) {
        super(parent, Annotations.handleOf(selectorAnnotation), selectorCoordinate);
        this.parentContext = parent;
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.util.IMessageSink
     *      #addMessage(java.lang.String, java.lang.Object[])
     */
    @Override
    public void addMessage(String format, Object... args) {
        this.parentContext.addMessage(format, args);
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.struct
     *      .SelectorAnnotationContext#getMethod()
     */
    @Override
    public MethodNode getMethod() {
        return this.parentContext.getMethod();
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.IInjectionPointContext
     *      #getAnnotationNode()
     */
    @Override
    public AnnotationNode getAnnotationNode() {
        return this.parentContext.getAnnotationNode();
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.struct
     *      .SelectorAnnotationContext#getAnnotation()
     */
    @Override
    public IAnnotationHandle getAnnotation() {
        return this.parentContext.getAnnotation();
    }
    
    @Override
    public String toString() {
        return String.format("%s->%s(%s)", this.parentContext, this.getSelectorAnnotation(), 
                this.getSelectorCoordinate(false));
    }

}
