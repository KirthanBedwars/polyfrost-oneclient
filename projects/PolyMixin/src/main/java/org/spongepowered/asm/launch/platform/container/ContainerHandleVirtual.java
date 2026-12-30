
package org.spongepowered.asm.launch.platform.container;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * A virtual container, used to marshal other containers around
 */
public class ContainerHandleVirtual implements IContainerHandle {
    
    /**
     * Name, used mainly for differentiation since containers are used as map
     * keys
     */
    private final String name;
    
    /**
     * Virtual attributes
     */
    private final Map<String, String> attributes = new HashMap<String, String>();
    
    /**
     * Virtual nested containers (might be real containers, depending on the
     * purpose of this container
     */
    private final Set<IContainerHandle> nestedContainers = new LinkedHashSet<IContainerHandle>();

    /**
     * .ctor
     * 
     * @param name Unique container name
     */
    public ContainerHandleVirtual(String name) {
        this.name = name;
    }
    
    /**
     * Get the name of this container
     */
    public String getName() {
        return this.name;
    }
    
    /**
     * Set a virtual attribute on this virtual container
     * 
     * @param key attribute key
     * @param value attribute value
     * @return fluent interface
     */
    public ContainerHandleVirtual setAttribute(String key, String value) {
        this.attributes.put(key, value);
        return this;
    }
    
    /**
     * Add a nested container to this virtual container
     * 
     * @param nested Nested container to add
     * @return fluent
     */
    public ContainerHandleVirtual add(IContainerHandle nested) {
        this.nestedContainers.add(nested);
        return this;
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.launch.platform.container.IContainerHandle
     *      #getAttribute(java.lang.String)
     */
    @Override
    public String getAttribute(String name) {
        return this.attributes.get(name);
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.launch.platform.container.IContainerHandle
     *      #getNestedContainers()
     */
    @Override
    public Collection<IContainerHandle> getNestedContainers() {
        return Collections.<IContainerHandle>unmodifiableSet(this.nestedContainers);
    }
    
    /* (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object obj) {
        return obj instanceof String && obj.toString().equals(this.name);
    }

    /* (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    /* (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return String.format("ContainerHandleVirtual(%s:%x)", this.name, this.hashCode());
    }
    
}
