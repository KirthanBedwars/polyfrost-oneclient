

package org.polyfrost.overflowanimations.mixins.v1.general.camera.view_bobbing;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.util.states.ViewBobbingStorage;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity_ViewBobbingTilt implements ViewBobbingStorage {
    @Unique
    private float overflowanimations$bobbingTilt = 0.0F;

    @Unique
    private float overflowanimations$previousBobbingTilt = 0.0F;

    @Inject(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;tickEffects()V", shift = At.Shift.BEFORE))
    private void overflowanimations$updatePreviousBobbingTiltValue(final CallbackInfo ci) {
        this.overflowanimations$previousBobbingTilt = this.overflowanimations$bobbingTilt;
    }

    @Override
    public void overflowanimations$setBobbingTilt(float bobbingTilt) {
        this.overflowanimations$bobbingTilt = bobbingTilt;
    }

    @Override
    public float overflowanimations$getBobbingTilt() {
        return this.overflowanimations$bobbingTilt;
    }

    @Override
    public float overflowanimations$getPreviousBobbingTilt() {
        return this.overflowanimations$previousBobbingTilt;
    }
}
