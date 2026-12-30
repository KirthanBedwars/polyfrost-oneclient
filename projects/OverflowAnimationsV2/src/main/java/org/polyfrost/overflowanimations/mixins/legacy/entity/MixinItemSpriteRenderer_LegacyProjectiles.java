

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import net.minecraft.client.render.entity.ItemSpriteRenderer;
import com.mojang.blaze3d.platform.GlStateManager;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.legacy.entity.LegacyItemRendering;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemSpriteRenderer.class)
public abstract class MixinItemSpriteRenderer_LegacyProjectiles {
    @ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlStateManager;rotatef(FFFF)V", ordinal = 0), index = 0)
    private float overflowanimations$mirrorYaw(final float angle) {
        return overflowanimations$shouldMirror() ? angle + 180.0F : angle;
    }

    @ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlStateManager;rotatef(FFFF)V", ordinal = 1), index = 0)
    private float overflowanimations$mirrorPitch(final float angle) {
        return overflowanimations$shouldMirror() ? -angle : angle;
    }

    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/ItemRenderer;renderItemInHand(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/resource/model/ModelTransformations$Type;)V"))
    private void overflowanimations$projectileTransforms(final CallbackInfo ci) {
        if (!OverflowAnimations.isEnabled()) {
            return;
        }
        final ItemsConfigCategory items = OverflowAnimationsConfig.instance().items;
        if (items.legacyProjectiles) {
            GlStateManager.translatef(0.0F, 0.25F, 0.0F);
        }

        LegacyItemRendering.applyTransform(items.projectilePositionX, items.projectilePositionY, items.projectilePositionZ, items.projectileRotationX, items.projectileRotationY, items.projectileRotationZ, items.projectileScale);
    }

    @Unique
    private static boolean overflowanimations$shouldMirror() {
        final ItemsConfigCategory items = OverflowAnimationsConfig.instance().items;
        return OverflowAnimations.isEnabled() && (items.legacyProjectiles || items.droppedItems2D.isOld());
    }
}
