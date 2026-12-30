
package org.spongepowered.asm.mixin.transformer;

import org.spongepowered.asm.launch.MixinInitialisationError;
import org.spongepowered.asm.service.IMixinInternal;

/**
 * Factory for the mixin transformer, concrete instances of this class are only
 * provided to services since only the service should be able to decide when the
 * mixin transformer is initialised. 
 */
public interface IMixinTransformerFactory extends IMixinInternal {
    
    /**
     * Create a new transformer.
     */
    public abstract IMixinTransformer createTransformer() throws MixinInitialisationError;

}
