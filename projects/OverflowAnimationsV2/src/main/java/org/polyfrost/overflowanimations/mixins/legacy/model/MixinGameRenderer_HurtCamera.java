

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.objectweb.asm.Opcodes;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.MovementConfigCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer_HurtCamera {
    @WrapOperation(method = "applyHurtCam", at = @At(value = "FIELD", opcode = Opcodes.GETFIELD, target = "Lnet/minecraft/world/entity/LivingEntity;hurtTime:I"))
    private int overflowanimations$hurtTime(final LivingEntity instance, final Operation<Integer> original) {
        final int hurtTime = original.call(instance);
        if (!OverflowAnimations.isEnabled()) {
            return hurtTime;
        }
        final MovementConfigCategory config = OverflowAnimationsConfig.instance().movement;
        if (config.disableHurtCamera) {
            return 0;
        }
        if (config.offsetHurtTiltTime && hurtTime >= instance.damagedTime) {
            return 0;
        }
        return hurtTime;
    }
}
