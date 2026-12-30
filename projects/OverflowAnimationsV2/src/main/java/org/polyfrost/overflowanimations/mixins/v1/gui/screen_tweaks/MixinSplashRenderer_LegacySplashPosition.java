

package org.polyfrost.overflowanimations.mixins.v1.gui.screen_tweaks;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.components.SplashRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(SplashRenderer.class)
public abstract class MixinSplashRenderer_LegacySplashPosition {
    //? if <26.1 {
    /*@ModifyExpressionValue(method = "render", at = @At(value = "CONSTANT", args = "floatValue=123.0"))
    *///?} else {
    @ModifyExpressionValue(method = "extractRenderState", at = @At(value = "CONSTANT", args = "floatValue=123.0"))
    //?}
    private float overflowanimations$legacySplashPosition(final float original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacySplashPosition) {
            return 90.0F;
        } else {
            return original;
        }
    }
}
