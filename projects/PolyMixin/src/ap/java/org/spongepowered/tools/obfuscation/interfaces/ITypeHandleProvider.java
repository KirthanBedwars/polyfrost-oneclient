
package org.spongepowered.tools.obfuscation.interfaces;

import javax.lang.model.type.TypeMirror;

import org.spongepowered.tools.obfuscation.mirror.TypeHandle;

/**
 * Manager object which cann supply {@link TypeHandle} instances
 */
public interface ITypeHandleProvider {

    /**
     * Generate a type handle for the specified type
     * 
     * @param name Type name (class name)
     * @return A new type handle or null if the type could not be found
     */
    public abstract TypeHandle getTypeHandle(String name);

    /**
     * Generate a type handle for the specified type, simulate the target using
     * the supplied type
     * 
     * @param name Type name (class name)
     * @param simulatedTarget Simulation target
     * @return A new type handle
     */
    public abstract TypeHandle getSimulatedHandle(String name, TypeMirror simulatedTarget);
    
}
