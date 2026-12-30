
package org.spongepowered.asm.launch;

import java.util.EnumSet;

import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

import cpw.mods.modlauncher.serviceapi.ILaunchPluginService.Phase;

/**
 * Interface for shunting classes through other parts of the Mixin subsystem
 * when they arrive at the plugin
 */
public interface IClassProcessor {
    
    /**
     * If this class processor wants to receive the {@link ClassNode} into
     * {@link #processClass}. Returning <tt>null</tt> is allowed in delegate to
     * later processors.
     *      
     * @param classType the class to consider
     * @param isEmpty if the class is empty at present (indicates no backing
     *      file found)
     * @param reason the reason for processing
     * @return the set of Phases the plugin wishes to be called back with
     */
    public abstract EnumSet<Phase> handlesClass(Type classType, boolean isEmpty, String reason);

    
    /**
     * Callback from the mixin plugin
     * 
     * @param phase The phase of the supplied class node
     * @param classNode the classnode to process
     * @param classType the name of the class
     * @param reason the reason for processing
     * @return true if the class was processed
     */
    public abstract boolean processClass(Phase phase, ClassNode classNode, Type classType, String reason);
    
    /**
     * Returns whether this generator can generate the specified class
     * 
     * @param classType Class to generate
     * @return true if this generator can generate the class
     */
    public abstract boolean generatesClass(Type classType);
    
    /**
     * Generate the specified class
     * 
     * @param classType Class to generate
     * @param classNode ClassNode to populate with the new class data
     * @return true if the class was generated
     */
    public abstract boolean generateClass(Type classType, ClassNode classNode);

}
