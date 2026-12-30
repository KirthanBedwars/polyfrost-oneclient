
package org.spongepowered.asm.launch.platform;

import java.util.Collection;

import org.spongepowered.asm.launch.platform.container.IContainerHandle;
import org.spongepowered.asm.mixin.MixinEnvironment.Phase;
import org.spongepowered.asm.util.Constants;
import org.spongepowered.asm.util.IConsumer;

/**
 * Service agents provide additional platform-specific extensions leveraged by
 * mixin services. Implementing this interface on an agent class will cause an
 * additional instance to be spun up by the service.
 */
public interface IMixinPlatformServiceAgent extends IMixinPlatformAgent {
    
    /**
     * Perform initialisation-stage logic for this agent 
     */
    public abstract void init();
    
    /**
     * Attempt to determine the side name from the current environment. Return
     * <tt>null</tt> if the side name cannot be determined by this agent. Return
     * side name or {@link Constants#SIDE_UNKNOWN} if the agent is able to
     * determine the side.
     */
    public abstract String getSideName();

    /**
     * Get environment-specific mixin containers
     */
    public abstract Collection<IContainerHandle> getMixinContainers();
    
    /**
     * Temp wiring
     * 
     * @param phase Initial phase
     * @param phaseConsumer Phase setter callback
     * @deprecated temporary
     */
    @Deprecated
    public abstract void wire(Phase phase, IConsumer<Phase> phaseConsumer);
    
    /**
     * Temp wiring - Called when the DEFAULT phase is started
     * @deprecated temporary 
     */
    @Deprecated
    public abstract void unwire();
    
}
