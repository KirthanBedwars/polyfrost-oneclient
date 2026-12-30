
package org.spongepowered.tools.obfuscation.interfaces;

import java.util.List;

import org.spongepowered.tools.obfuscation.ObfuscationEnvironment;
import org.spongepowered.tools.obfuscation.mapping.IMappingConsumer;

/**
 * Manages obfuscation things
 */
public interface IObfuscationManager {

    /**
     * Initialise the obfuscation environments
     */
    public abstract void init();

    /**
     * Get the obfuscation mapping source
     */
    public abstract IObfuscationDataProvider getDataProvider();
    
    /**
     * Get the reference manager
     */
    public abstract IReferenceManager getReferenceManager();

    /**
     * Create a new mapping consumer
     */
    public abstract IMappingConsumer createMappingConsumer();

    /**
     * Get available obfuscation environments within this manager
     */
    public abstract List<ObfuscationEnvironment> getEnvironments();

    /**
     * Write out generated mappings to the target environments
     */
    public abstract void writeMappings();

    /**
     * Write out generated refmap 
     */
    public abstract void writeReferences();
    
}
