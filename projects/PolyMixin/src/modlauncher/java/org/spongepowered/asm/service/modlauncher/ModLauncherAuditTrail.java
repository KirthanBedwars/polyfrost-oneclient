
package org.spongepowered.asm.service.modlauncher;

import java.util.function.Consumer;

import org.spongepowered.asm.service.IMixinAuditTrail;

/**
 * Audit trail adapter for ModLauncher
 */
public class ModLauncherAuditTrail implements IMixinAuditTrail {
    
    private static final String APPLY_MIXIN_ACTIVITY = "APP";
    private static final String POST_PROCESS_ACTIVITY = "DEC";
    private static final String GENERATE_ACTIVITY = "GEN";
    
    /**
     * Current audit trail class name 
     */
    private String currentClass;
    
    /**
     * Audit trail consumer
     */
    private Consumer<String[]> consumer;

    /**
     * @param className current class name
     * @param consumer audit trail consumer which sinks audit trail actions
     */
    public void setConsumer(String className, Consumer<String[]> consumer) {
        this.currentClass = className;
        this.consumer = consumer;
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.service.IMixinAuditTrail#onApply(
     *      java.lang.String, java.lang.String)
     */
    @Override
    public void onApply(String className, String mixinName) {
        this.writeActivity(className, ModLauncherAuditTrail.APPLY_MIXIN_ACTIVITY, mixinName);
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.service.IMixinAuditTrail#onPostProcess(
     *      java.lang.String)
     */
    @Override
    public void onPostProcess(String className) {
        this.writeActivity(className, ModLauncherAuditTrail.POST_PROCESS_ACTIVITY);
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.service.IMixinAuditTrail#onGenerate(
     *      java.lang.String, java.lang.String)
     */
    @Override
    public void onGenerate(String className, String generatorName) {
        this.writeActivity(className, ModLauncherAuditTrail.GENERATE_ACTIVITY);
    }

    private void writeActivity(String className, String... activity) {
        if (this.consumer != null && className.equals(this.currentClass)) {
            this.consumer.accept(activity);
        }
    }

}
