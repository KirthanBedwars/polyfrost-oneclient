
package org.spongepowered.tools.obfuscation;

import java.util.Collection;

import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import javax.tools.Diagnostic.Kind;

import org.spongepowered.tools.obfuscation.interfaces.IMixinAnnotationProcessor;
import org.spongepowered.tools.obfuscation.interfaces.IMixinValidator;
import org.spongepowered.tools.obfuscation.interfaces.IOptionProvider;
import org.spongepowered.tools.obfuscation.mirror.AnnotationHandle;
import org.spongepowered.tools.obfuscation.mirror.TypeHandle;

/**
 * Base class for mixin validators
 */
public abstract class MixinValidator implements IMixinValidator {
    
    /**
     * Processing environment for this validator, used for raising compiler
     * errors and warnings 
     */
    protected final ProcessingEnvironment processingEnv;
    
    /**
     * Messager to use to output errors and warnings
     */
    protected final Messager messager;
    
    /**
     * Option provider 
     */
    protected final IOptionProvider options;
    
    /**
     * Pass to run this validator in 
     */
    protected final ValidationPass pass;

    /**
     * ctor
     * 
     * @param ap Processing environment
     * @param pass Validation pass being performed
     */
    public MixinValidator(IMixinAnnotationProcessor ap, ValidationPass pass) {
        this.processingEnv = ap.getProcessingEnvironment();
        this.messager = ap;
        this.options = ap;
        this.pass = pass;
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.tools.obfuscation.IMixinValidator#validate(
     *      org.spongepowered.tools.obfuscation.IMixinValidator.ValidationPass,
     *      javax.lang.model.element.TypeElement,
     *      org.spongepowered.tools.obfuscation.AnnotationHandle,
     *      java.util.Collection)
     */
    @Override
    public final boolean validate(ValidationPass pass, TypeElement mixin, AnnotationHandle annotation, Collection<TypeHandle> targets) {
        if (pass != this.pass) {
            return true;
        }
        
        return this.validate(mixin, annotation, targets);
    }

    protected abstract boolean validate(TypeElement mixin, AnnotationHandle annotation, Collection<TypeHandle> targets);
    
    /**
     * Output a compiler note
     * 
     * @param note Message
     * @param element Element to attach the note to
     */
    protected final void note(String note, Element element) {
        this.messager.printMessage(Kind.NOTE, note, element);
    }
    
    /**
     * Output a compiler note
     * 
     * @param warning Message
     * @param element Element to attach the warning to
     * @param suppressedBy {@link SuppressWarnings} value to support
     */
    protected final void warning(String warning, Element element, String suppressedBy) {
        this.messager.printMessage(Kind.WARNING, warning, element);
    }
    
    /**
     * Output a compiler note
     * 
     * @param error Message
     * @param element Element to attach the error to
     */
    protected final void error(String error, Element element) {
        this.messager.printMessage(Kind.ERROR, error, element);
    }

    protected final Collection<TypeMirror> getMixinsTargeting(TypeMirror targetType) {
        return AnnotatedMixins.getMixinsForEnvironment(this.processingEnv).getMixinsTargeting(targetType);
    }
}
