

package org.polyfrost.overflowanimations.mixins.v1.rendering.blocks;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(BiomeSpecialEffects.class)
public abstract class MixinBiomeSpecialEffects_DisableWaterBiomeTint {
    @Shadow
    @Final
    private int waterColor;

    @Definition(id = "waterColor", field = "Lnet/minecraft/world/level/biome/BiomeSpecialEffects;waterColor:I")
    @Expression("this.waterColor")
    @ModifyExpressionValue(method = "waterColor", at = @At("MIXINEXTRAS:EXPRESSION"))
    private int overflowanimations$oldWaterColor(final int original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldWaterColorEffects) {
            if (this.waterColor == 6388580/*Swamp Water Color*/) {
                return 0xFFe0FFAE;
            } else {
                return -1;
            }
        } else {
            return original;
        }
    }
}
