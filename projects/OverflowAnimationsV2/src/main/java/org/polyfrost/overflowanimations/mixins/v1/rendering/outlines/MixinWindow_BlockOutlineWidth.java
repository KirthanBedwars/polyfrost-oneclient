

package org.polyfrost.overflowanimations.mixins.v1.rendering.outlines;

import com.mojang.blaze3d.platform.Window;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(Window.class)
public abstract class MixinWindow_BlockOutlineWidth {
    @ModifyReturnValue(method = "getAppropriateLineWidth", at = @At("RETURN"))
    private float overflowanimations$oldBlockOutline(final float lineWidth) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.blockOutlineRendering) {
            return lineWidth * 0.8F;
        } else {
            return lineWidth;
        }
    }
}
