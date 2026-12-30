

package org.polyfrost.overflowanimations.mixins.legacy.firstperson;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity_SwingSpeed {
    @ModifyReturnValue(method = "getArmSwingDuration", at = @At("RETURN"))
    private int overflowanimations$customSwingSpeed(final int original) {
        return LegacyFirstPerson.swingDuration((LivingEntity) (Object) this, original);
    }
}
