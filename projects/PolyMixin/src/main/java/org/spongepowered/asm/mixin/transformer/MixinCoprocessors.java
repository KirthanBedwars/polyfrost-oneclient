
package org.spongepowered.asm.mixin.transformer;

import java.util.ArrayList;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.transformer.MixinCoprocessor.ProcessResult;
import org.spongepowered.asm.util.perf.Profiler;
import org.spongepowered.asm.util.perf.Profiler.Section;

/**
 * Convenience list of coprocessors
 */
class MixinCoprocessors extends ArrayList<MixinCoprocessor> {

    private static final long serialVersionUID = 1L;
    
    /**
     * Profiler 
     */
    private final Profiler profiler;

    MixinCoprocessors() {
        this.profiler = Profiler.getProfiler("mixin");
    }

    /**
     * Process the supplied class using all registered coprocessors. If the
     * class is transformed, or should be passed through (rather than treated as
     * a mixin target) then this is indicated by the return value.
     * 
     * @param className Name of the target class
     * @param classNode Classnode of the target class
     * @return result indicating whether the class was transformed, and whether
     *      or not to passthrough instead of apply mixins
     */
    ProcessResult process(String className, ClassNode classNode) {
        Section timer = this.profiler.begin("coprocessor");
        ProcessResult result = ProcessResult.NONE;
        for (MixinCoprocessor coprocessor : this) {
            result = coprocessor.process(className, classNode).with(result);
        }
        timer.end();
        return result;
    }

    /**
     * Perform postprocessing actions on the supplied class using all registered
     * coprocessors.
     * 
     * @param className Name of the target class
     * @param classNode Classnode of the target class
     * @return true if the coprocessor applied any transformations
     */
    boolean postProcess(String className, ClassNode classNode) {
        Section timer = this.profiler.begin("coprocessor");
        boolean transformed = false;
        for (MixinCoprocessor coprocessor : this) {
            transformed |= coprocessor.postProcess(className, classNode);
        }
        timer.end();
        return transformed;
    }
    
}
