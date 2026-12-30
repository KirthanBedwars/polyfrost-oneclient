
package org.spongepowered.asm.mixin.transformer;

import java.util.HashMap;
import java.util.Map;

import org.spongepowered.asm.mixin.throwables.MixinError;
import org.spongepowered.asm.service.ISyntheticClassInfo;
import org.spongepowered.asm.service.ISyntheticClassRegistry;

/**
 * Implementation of synthetic class registry. This exists to maintain a list of
 * classes that the {@link MixinTransformer mixin pipeline} needs to accept in
 * order to generate. This used to be done on an on-demand basis under
 * LaunchWrapper but under ModLauncher we need to handle this more delicately
 * so this registry simply acts as a bridge between pipeline elements which need
 * to generate synthetic classes, and the entry point to the processing
 * pipeline.
 */
class SyntheticClassRegistry implements ISyntheticClassRegistry {
    
    /**
     * Map of class name to {@link ISyntheticClassInfo} structs
     */
    private final Map<String, ISyntheticClassInfo> classes = new HashMap<String, ISyntheticClassInfo>();

    SyntheticClassRegistry() {
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.service.ISyntheticClassRegistry
     *      #findSyntheticClass(java.lang.String)
     */
    @Override
    public ISyntheticClassInfo findSyntheticClass(String name) {
        if (name == null) {
            return null;
        }
        return this.classes.get(name.replace('.', '/'));
    }
    
    /**
     * Package-private
     */
    void registerSyntheticClass(ISyntheticClassInfo sci) {
        String name = sci.getName();
        ISyntheticClassInfo info = this.classes.get(name);
        if (info != null) {
            if (info == sci) {
                return;
            }
            throw new MixinError("Synthetic class with name " + name + " was already registered by " + info.getMixin()
                + ". Duplicate being registered by " + sci.getMixin());
        }
        this.classes.put(name, sci);
    }

}
