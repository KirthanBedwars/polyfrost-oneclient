
package org.spongepowered.asm.launch.platform.container;

import java.io.File;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

import org.spongepowered.asm.launch.platform.MainAttributes;

/**
 * Container handle which directly replaces the use of classpath location URIs
 * from previous mixin versions
 */
public class ContainerHandleURI implements IContainerHandle {
    
    /**
     * Target URI
     */
    private final URI uri;

    /**
     * "Main" manifest attributes from the container
     */
    private final MainAttributes attributes;

    public ContainerHandleURI(URI uri) {
        this.uri = uri;
        this.attributes = MainAttributes.of(uri);
    }
    
    /**
     * Get the URI for this handle
     */
    public URI getURI() {
        return this.uri;
    }
    
    /**
     * Get the container file
     */
    @Deprecated
    public File getFile() {
        return this.uri != null && "file".equals(this.uri.getScheme()) ? new File(this.uri) : null;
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
        return Collections.<IContainerHandle>emptyList();
    }
    
    /* (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof ContainerHandleURI)) {
            return false;
        }
        return this.uri.equals(((ContainerHandleURI)other).uri);
    }
    
    /* (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        return this.uri.hashCode();
    }
    
    /* (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return String.format("ContainerHandleURI(%s)", this.uri);
    }

}
