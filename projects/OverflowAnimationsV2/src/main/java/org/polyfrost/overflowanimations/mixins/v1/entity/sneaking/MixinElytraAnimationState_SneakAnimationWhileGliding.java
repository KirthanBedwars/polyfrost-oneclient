

package org.polyfrost.overflowanimations.mixins.v1.entity.sneaking;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.ElytraAnimationState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting;

@Mixin(ElytraAnimationState.class)
public class MixinElytraAnimationState_SneakAnimationWhileGliding {
    // TODO: is needed?
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isCrouching()Z"))
    private boolean overflowanimations$sneakAnimationWhileGliding(final LivingEntity instance, final Operation<Boolean> original) {
        final boolean isCrouching = original.call(instance);
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.sneakAnimation.compareTo(SneakAnimationSetting.V1_13) <= 0) {
            return isCrouching || instance.isShiftKeyDown();
        } else {
            return isCrouching;
        }
    }
}
