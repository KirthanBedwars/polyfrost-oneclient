
package org.spongepowered.asm.launch.platform;

import java.lang.reflect.Method;

import org.spongepowered.asm.logging.ILogger;
import org.spongepowered.asm.launch.platform.container.IContainerHandle;
import org.spongepowered.asm.mixin.MixinEnvironment.Phase;
import org.spongepowered.asm.service.MixinService;
import org.spongepowered.asm.util.IConsumer;

/**
 * Platform agent base class
 */
public abstract class MixinPlatformAgentAbstract implements IMixinPlatformAgent {

    /**
     * Logger 
     */
    protected static final ILogger logger = MixinService.getService().getLogger("mixin");
    
    protected MixinPlatformManager manager;
    
    /**
     * URI to the container
     */
    protected IContainerHandle handle;
    
    /**
     * Ctor
     */
    protected MixinPlatformAgentAbstract() {
    }
    
    @Override
    public AcceptResult accept(MixinPlatformManager manager, IContainerHandle handle) {
        this.manager = manager;
        this.handle = handle;
        return AcceptResult.ACCEPTED;
    }

    @Override
    public String getPhaseProvider() {
        return null;
    }
    
    @Override
    public void prepare() {
    }
    
    @Override
    public void initPrimaryContainer() {
    }

    @Override
    public void inject() {
    }

    @Override
    public String toString() {
        return String.format("PlatformAgent[%s:%s]", this.getClass().getSimpleName(), this.handle);
    }

    protected static String invokeStringMethod(ClassLoader classLoader, String className, String methodName) {
        try {
            Class<?> clazz = Class.forName(className, false, classLoader);
            Method method = clazz.getDeclaredMethod(methodName);
            return ((Enum<?>)method.invoke(null)).name();
        } catch (Exception ex) {
            return null;
        }
    }

    // AMS - Temp
    
    /**
     * Temp wiring. Called when the initial phase is spun up in the environment.
     * 
     * @param phase Initial phase
     * @param phaseConsumer Delegate for the service (or agents) to trigger
     *      later phases
     * @deprecated temporary
     */
    @Deprecated
    public void wire(Phase phase, IConsumer<Phase> phaseConsumer) {
    }
    
    /**
     * Called when the DEFAULT phase is started
     * @deprecated temporary 
     */
    @Deprecated
    public void unwire() {
    }
    
}
