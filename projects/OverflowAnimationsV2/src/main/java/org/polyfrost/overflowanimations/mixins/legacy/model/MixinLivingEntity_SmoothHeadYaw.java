

package org.polyfrost.overflowanimations.mixins.legacy.model;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.util.Mth;
import org.polyfrost.overflowanimations.legacy.model.HeadYawLerp;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity_SmoothHeadYaw implements HeadYawLerp {
    @Shadow
    public float headYaw;

    @Unique
    private float overflowanimations$lerpHeadYaw;

    @Unique
    private int overflowanimations$lerpHeadSteps;

    @Override
    public void overflowanimations$lerpHeadTo(final float headYaw, final int steps) {
        this.overflowanimations$lerpHeadYaw = headYaw;
        this.overflowanimations$lerpHeadSteps = steps;
    }

    @Override
    public void overflowanimations$tickHeadLerp() {
        if (this.overflowanimations$lerpHeadSteps > 0) {
            this.headYaw += Mth.wrapDegrees(this.overflowanimations$lerpHeadYaw - this.headYaw) / this.overflowanimations$lerpHeadSteps;
            this.overflowanimations$lerpHeadSteps--;
        }
    }

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void overflowanimations$onMobTick(final CallbackInfo ci) {
        this.overflowanimations$tickHeadLerp();
    }
}
