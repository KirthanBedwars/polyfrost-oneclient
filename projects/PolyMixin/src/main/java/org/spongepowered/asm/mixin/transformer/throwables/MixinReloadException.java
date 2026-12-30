
package org.spongepowered.asm.mixin.transformer.throwables;

import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.throwables.MixinException;

/**
 * An exception that occurs when a mixin reloads and does something it is
 * normally allowed to do but isn't due to reloading restrictions.
 */
public class MixinReloadException extends MixinException {
    
    private static final long serialVersionUID = 2L;

    private final IMixinInfo mixinInfo;

    public MixinReloadException(IMixinInfo mixinInfo, String message) {
        super(message);
        this.mixinInfo = mixinInfo;
    }

    public IMixinInfo getMixinInfo() {
        return this.mixinInfo;
    }
    
}
