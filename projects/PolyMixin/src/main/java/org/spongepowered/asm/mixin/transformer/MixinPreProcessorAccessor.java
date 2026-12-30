
package org.spongepowered.asm.mixin.transformer;

import org.spongepowered.asm.mixin.transformer.MixinInfo.MixinClassNode;

/**
 * Bytecode preprocessor for accessor mixins 
 */
class MixinPreProcessorAccessor extends MixinPreProcessorInterface {

    public MixinPreProcessorAccessor(MixinInfo mixin, MixinClassNode classNode) {
        super(mixin, classNode);
    }

}
