

package org.polyfrost.overflowanimations.mixins.v1.entity.projectiles.age;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.projectile.EyeOfEnder;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(EyeOfEnder.class)
public abstract class MixinEyeOfEnder_AgeCheck {
    @WrapOperation(method = "shouldRenderAtSqrDistance", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/projectile/EyeOfEnder;tickCount:I", opcode = Opcodes.GETFIELD))
    private int overflowanimations$projectileAgeCheck(final EyeOfEnder instance, final Operation<Integer> original) {
        final int originalTick = original.call(instance);
        if (OverflowAnimations.isEnabled() && !OverflowAnimationsConfig.instance().other.projectileAgeCheck) {
            return originalTick + 2;
        } else {
            return originalTick;
        }
    }
}
