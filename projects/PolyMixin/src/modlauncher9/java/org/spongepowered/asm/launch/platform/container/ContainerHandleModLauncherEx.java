
package org.spongepowered.asm.launch.platform.container;

import java.nio.file.Path;

import cpw.mods.jarhandling.SecureJar;

/**
 * ModLauncher root container for ModLauncher 9+
 */
public class ContainerHandleModLauncherEx extends ContainerHandleModLauncher {

    /**
     * Container handle for secure jar resources offered by ModLauncher
     */
    static class SecureJarResource extends ContainerHandleURI {

        private SecureJar jar;

        public SecureJarResource(SecureJar resource) {
            super(resource.getPrimaryPath().toUri());
            this.jar = resource;
        }
        
        public String getName() {
            return this.jar.name();
        }
        
        public Path getPath() {
            return this.jar.getPrimaryPath();
        }
        
        @Override
        public String toString() {
            return String.format("SecureJarResource(%s)", this.getName());
        }

    }

    public ContainerHandleModLauncherEx(String name) {
        super(name);
    }
    
    @Override
    public void addResource(Object resource) {
        if (resource instanceof SecureJar) {
            this.add(new SecureJarResource((SecureJar)resource));
        } else {
            super.addResource(resource);
        }
    }

}
