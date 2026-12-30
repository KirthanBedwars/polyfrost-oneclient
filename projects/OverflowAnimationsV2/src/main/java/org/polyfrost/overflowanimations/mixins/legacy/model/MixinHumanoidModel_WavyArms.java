

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.render.model.ModelPart;
import net.minecraft.client.render.model.entity.HumanoidModel;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import org.objectweb.asm.Opcodes;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public abstract class MixinHumanoidModel_WavyArms {
    @Shadow
    public ModelPart rightArm;

    @Shadow
    public ModelPart leftArm;

    @Inject(method = "setupAnimation", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;cos(F)F", ordinal = 2))
    private void overflowanimations$wavyArms(final float walkAnimationProgress, final float walkAnimationSpeed, final float bob, final float yaw, final float pitch, final float scale, final Entity entity, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.wavyArms) {
            this.rightArm.rotationX = Mth.cos(walkAnimationProgress * 0.6662F + (float) Math.PI) * 2.0F * walkAnimationSpeed;
            this.rightArm.rotationZ = (Mth.cos(walkAnimationProgress * 0.2312F) + 1.0F) * walkAnimationSpeed;
            this.leftArm.rotationX = Mth.cos(walkAnimationProgress * 0.6662F) * 2.0F * walkAnimationSpeed;
            this.leftArm.rotationZ = (Mth.cos(walkAnimationProgress * 0.2812F) - 1.0F) * walkAnimationSpeed;
        }
    }

    @WrapWithCondition(method = "setupAnimation", at = @At(value = "FIELD", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/render/model/ModelPart;rotationZ:F", ordinal = 2))
    private boolean overflowanimations$keepWavyArm(final ModelPart part, final float value) {
        return !(OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.wavyArms);
    }
}
