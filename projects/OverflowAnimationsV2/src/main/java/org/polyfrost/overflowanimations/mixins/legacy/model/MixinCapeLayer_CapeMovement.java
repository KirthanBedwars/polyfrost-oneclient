

package org.polyfrost.overflowanimations.mixins.legacy.model;

import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.render.entity.PlayerRenderer;
import net.minecraft.client.render.entity.layer.CapeLayer;
import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.util.Mth;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.model.LegacyEyeHeight;
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CapeLayer.class)
public abstract class MixinCapeLayer_CapeMovement {
    @Shadow
    @Final
    private PlayerRenderer parent;

    @Inject(method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;FFFFFFF)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlStateManager;translatef(FFF)V", ordinal = 0))
    private void overflowanimations$followSneakingBody(final CallbackInfo ci, @Local(argsOnly = true) final AbstractClientPlayer entity) {
        if (overflowanimations$modern() && entity.isSneaking()) {
            if (!LegacyEyeHeight.isOldSneakModel()) {
                GlStateManager.translatef(0.0F, 0.2F, 0.0F);
            }

            GlStateManager.rotatef(this.parent.getModel().body.rotationX * 57.295776F, 1.0F, 0.0F, 0.0F);
        }
    }

    @ModifyExpressionValue(method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;FFFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;isSneaking()Z"))
    private boolean overflowanimations$removeSneakFlap(final boolean original) {
        return original && !overflowanimations$modern();
    }

    @ModifyArg(method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;FFFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;sin(F)F", ordinal = 0))
    private float overflowanimations$modernBodyYawSin(final float original, @Local(argsOnly = true) final AbstractClientPlayer entity, @Local(argsOnly = true, ordinal = 2) final float tickDelta) {
        return overflowanimations$modern() ? overflowanimations$bodyYawRadians(entity, tickDelta) : original;
    }

    @ModifyArg(method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;FFFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;cos(F)F", ordinal = 0))
    private float overflowanimations$modernBodyYawCos(final float original, @Local(argsOnly = true) final AbstractClientPlayer entity, @Local(argsOnly = true, ordinal = 2) final float tickDelta) {
        return overflowanimations$modern() ? overflowanimations$bodyYawRadians(entity, tickDelta) : original;
    }

    @Expression("(float) (? * ? + ? * ?) * 100.0")
    @ModifyExpressionValue(method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;FFFFFFF)V", at = @At("MIXINEXTRAS:EXPRESSION"))
    private float overflowanimations$modernLean(final float original) {
        return overflowanimations$modern() ? Math.min(original, 150.0F) : original;
    }

    @Expression("(float) (? * ? - ? * ?) * 100.0")
    @ModifyExpressionValue(method = "render(Lnet/minecraft/client/player/AbstractClientPlayer;FFFFFFF)V", at = @At("MIXINEXTRAS:EXPRESSION"))
    private float overflowanimations$modernSideLean(final float original) {
        return overflowanimations$modern() ? Mth.clamp(original, -20.0F, 20.0F) : original;
    }

    @Unique
    private static boolean overflowanimations$modern() {
        return OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().movement.capeMovement == CapeMovementSetting.V1_13;
    }

    @Unique
    private static float overflowanimations$bodyYawRadians(final AbstractClientPlayer entity, final float tickDelta) {
        return (entity.lastBodyYaw + Mth.wrapDegrees(entity.bodyYaw - entity.lastBodyYaw) * tickDelta) * (float) Math.PI / 180.0F;
    }
}
