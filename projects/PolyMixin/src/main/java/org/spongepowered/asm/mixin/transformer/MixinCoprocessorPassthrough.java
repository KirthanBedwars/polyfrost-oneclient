
package org.spongepowered.asm.mixin.transformer;

import java.util.HashSet;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;

/**
 * Passthrough coprocessor which simply keeps track of classes which are
 * loadable.
 */
class MixinCoprocessorPassthrough extends MixinCoprocessor {
    
    /**
     * Loadable classes within mixin packages
     */
    private final Set<String> loadable = new HashSet<String>();

    MixinCoprocessorPassthrough() {
    }
    
    @Override
    String getName() {
        return "passthrough";
    }

    @Override
    public void onPrepare(MixinInfo mixin) {
        if (mixin.isLoadable()) {
            this.registerLoadable(mixin.getClassName());
        }
    }

    void registerLoadable(String className) {
        this.loadable.add(className);
    }
    
    @Override
    ProcessResult process(String className, ClassNode classNode) {
        return this.loadable.contains(className) ? ProcessResult.PASSTHROUGH_NONE : ProcessResult.NONE;
    }

}
