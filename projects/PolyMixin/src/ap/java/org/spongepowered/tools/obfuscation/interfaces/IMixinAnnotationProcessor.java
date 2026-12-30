
package org.spongepowered.tools.obfuscation.interfaces;

import javax.annotation.processing.ProcessingEnvironment;

import org.spongepowered.asm.util.ITokenProvider;

/**
 * Interface for annotation processor core
 */
public interface IMixinAnnotationProcessor extends IMessagerSuppressible, IOptionProvider {

    /**
     * Detected compiler argument, specifies the behaviour of some operations
     * for compatibility purposes.
     */
    public static enum CompilerEnvironment {
        
        /**
         * Default environment
         */
        JAVAC,
        
        /**
         * Eclipse 
         */
        JDT
        
    }

    /**
     * Get the detected compiler environment
     */
    public abstract CompilerEnvironment getCompilerEnvironment();

    /**
     * Get the underlying processing environment
     */
    public abstract ProcessingEnvironment getProcessingEnvironment();

    /**
     * Get the obfuscation manager
     */
    public abstract IObfuscationManager getObfuscationManager();
    
    /**
     * Get the token provider
     */
    public abstract ITokenProvider getTokenProvider();
    
    /**
     * Get the type handle provider
     */
    public abstract ITypeHandleProvider getTypeProvider();

    /**
     * Get the javadoc provider
     */
    public abstract IJavadocProvider getJavadocProvider();

}
