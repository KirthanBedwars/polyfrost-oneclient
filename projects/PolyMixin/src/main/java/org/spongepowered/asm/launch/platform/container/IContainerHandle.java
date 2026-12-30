
package org.spongepowered.asm.launch.platform.container;

import java.util.Collection;

/**
 * Interface for container handles. Previously resources considered by Mixin
 * were indexed by URI but in order to provide more flexibility the container
 * handle system now wraps URIs in a more expressive object, and provides
 * support for both virtual containers and nested container resolution.
 */
public interface IContainerHandle {

    /**
     * Retrieve the value of attribute with the specified name, or null if not
     * present
     * 
     * @param name attribute name
     * @return attribute value or null if not present
     */
    public abstract String getAttribute(String name);
    
    /**
     * Get nested containers from this container, allows a container to detect
     * and return containers within itself. For example a folder container
     * detecting and returning file containers, or a virtual container returning
     * real containers after a scan.
     */
    public abstract Collection<IContainerHandle> getNestedContainers();

}
