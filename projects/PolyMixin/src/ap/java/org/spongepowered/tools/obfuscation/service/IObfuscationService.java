
package org.spongepowered.tools.obfuscation.service;

import java.util.Collection;
import java.util.Set;

import org.spongepowered.tools.obfuscation.interfaces.IMixinAnnotationProcessor;

/**
 * Service interface for obfuscation services
 */
public interface IObfuscationService {
    
    /**
     * Get all options supported by this service
     * 
     * @return supported options as a Set
     */
    public abstract Set<String> getSupportedOptions();

    /**
     * This method should return a collection of available obfuscation types
     * supported by this service
     *  
     * @param ap Annotation Processor instance
     * @return available obfuscation types or null
     */
    public abstract Collection<ObfuscationTypeDescriptor> getObfuscationTypes(IMixinAnnotationProcessor ap);
    
}
