

package org.polyfrost.overflowanimations.mixins.v1.entity.projectiles;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.state.ThrownItemRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.Fireball;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.util.TransformUtilKt;

@Mixin(ThrownItemRenderer.class)
public abstract class MixinThrownItemRenderer_ProjectileTransforms {
    @Unique
    private boolean overflowanimations$isFireball = false;

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/ThrownItemRenderState;F)V", at = @At("TAIL"))
    private void overflowanimations$storeFireball(final Entity entity, final ThrownItemRenderState state, final float partialTicks, final CallbackInfo ci) {
        this.overflowanimations$isFireball = entity instanceof Fireball;
    }

    //? if <26.1 {
    /*@Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ThrownItemRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"))
    *///?} else {
    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ThrownItemRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"))
    //?}
    private void overflowanimations$projectileTransforms(final CallbackInfo ci, @Local(argsOnly = true) final PoseStack poseStack) {
        if (OverflowAnimations.isEnabled()) {
            final ItemsConfigCategory items = OverflowAnimationsConfig.instance().items;
            if (this.overflowanimations$isFireball) {
                TransformUtilKt.applyLegacyTransform(poseStack, items.fireballPositionX, items.fireballPositionY, items.fireballPositionZ, items.fireballRotationX, items.fireballRotationY, items.fireballRotationZ, items.fireballScale);
            } else {
                TransformUtilKt.applyLegacyTransform(poseStack, items.projectilePositionX, items.projectilePositionY, items.projectilePositionZ, items.projectileRotationX, items.projectileRotationY, items.projectileRotationZ, items.projectileScale);
            }
        }
    }
}
