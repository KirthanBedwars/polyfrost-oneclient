

package org.polyfrost.overflowanimations.mixins.v1.entity.sneaking;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.model.object.equipment.ElytraModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting;

@Mixin(ElytraModel.class)
public class MixinElytraModel_SneakTranslation {
    @ModifyExpressionValue(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At(value = "CONSTANT", args = "floatValue=3.0"))
    private float overflowanimations$fixSneakTranslationWhileGliding(final float original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.sneakAnimation == SneakAnimationSetting.V1_7) {
            return 0.0F;
        } else {
            return original;
        }
    }
}
