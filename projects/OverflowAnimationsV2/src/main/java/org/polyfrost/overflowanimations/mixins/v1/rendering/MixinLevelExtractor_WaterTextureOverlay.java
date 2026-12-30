

package org.polyfrost.overflowanimations.mixins.v1.rendering;

//? if >=26.3 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.extract.LevelExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//?}

//? if >=26.3 {
@Mixin(LevelExtractor.class)
public abstract class MixinLevelExtractor_WaterTextureOverlay {
    @ModifyExpressionValue(method = "extractPlayerState", at = @At(value = "CONSTANT", args = "floatValue=0.1"))
    private static float overflowanimations$useOldWaterOverlayOpacity(final float original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldWaterOverlayOpacity) {
            return 0.5F;
        } else {
            return original;
        }
    }
}
//?}
