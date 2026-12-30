

package org.polyfrost.overflowanimations.mixins.v1.general.camera.sneaking;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.EntityUtilKt;
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting;

@Mixin(Camera.class)
public abstract class MixinCamera_Sneaking {
    // only written, to snap the interpolated eye height
    @SuppressWarnings("UnusedVariable")
    @Shadow
    private float eyeHeightOld;

    @Shadow
    private float eyeHeight;

    @Shadow
    private Entity entity;

    //? if <26.1 {
    /*@Inject(method = "setup", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V", shift = At.Shift.AFTER))
    *///?} else {
    @Inject(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V", shift = At.Shift.AFTER))
    //?}
    private void overflowanimations$removeSmoothSneaking(final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && !OverflowAnimationsConfig.instance().movement.sneakAnimation.isSmooth()) {
            this.eyeHeightOld = this.eyeHeight;
            this.eyeHeight = this.overflowanimations$getSneakingEyeHeight();
        }
    }

    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getEyeHeight()F"))
    private float overflowanimations$useOldEyeHeight(final Entity instance, final Operation<Float> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.sneakEyeHeight.isLegacy()) {
            return this.overflowanimations$getSneakingEyeHeight();
        } else {
            return original.call(instance);
        }
    }

    @WrapOperation(method = "tick", at = @At(value = "FIELD", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/Camera;eyeHeight:F"))
    private void overflowanimations$oldSneakAnimationInterpolation(final Camera instance, final float value, final Operation<Void> original) {
        final SneakAnimationSetting sneakAnimation = OverflowAnimationsConfig.instance().movement.sneakAnimation;
        if (OverflowAnimations.isEnabled() && sneakAnimation != SneakAnimationSetting.VANILLA && sneakAnimation != SneakAnimationSetting.V1_14 && this.entity.isCrouching()) {
            if (sneakAnimation == SneakAnimationSetting.V1_7 && this.entity.getEyeHeight() < this.eyeHeight) {
                this.eyeHeight = this.overflowanimations$getSneakingEyeHeight();
                return;
            } else if (!overflowanimations$isLongUnsneak() && this.entity.getEyeHeight() > this.eyeHeight) {
                this.eyeHeight = this.entity.getEyeHeight(Pose.STANDING) * EntityUtilKt.getScale(this.entity);
                return;
            }
        }

        if (OverflowAnimations.isEnabled() && sneakAnimation.isSmooth() && overflowanimations$isLongUnsneak() && value > this.eyeHeight) {
            original.call(instance, this.eyeHeight + (value - this.eyeHeight) * 1.2F);
            return;
        }

        original.call(instance, value);
    }

    @Unique
    private boolean overflowanimations$isLongUnsneak() {
        return OverflowAnimationsConfig.instance().movement.longerUnsneak.isOld();
    }

    @Unique
    private float overflowanimations$getSneakingEyeHeight() {
        final float currentEyeHeight = this.entity.getEyeHeight();
        if (OverflowAnimations.isEnabled() &&
                OverflowAnimationsConfig.instance().movement.sneakEyeHeight.isLegacy() &&
                this.entity.hasPose(Pose.CROUCHING) &&
                this.entity instanceof Player player &&
                player.canPlayerFitWithinBlocksAndEntitiesWhen(Pose.STANDING)) {
            return 1.54F * player.getScale();
        } else {
            return currentEyeHeight;
        }
    }
}
