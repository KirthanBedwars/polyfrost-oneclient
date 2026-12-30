

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import net.minecraft.client.render.entity.ItemFrameRenderer;
import net.minecraft.client.render.entity.ItemRenderer;
import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.entity.decoration.ItemFrameEntity;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFrameRenderer.class)
public abstract class MixinItemFrameRenderer_FlatItems {
    @Shadow
    private ItemRenderer itemRenderer;

    @Inject(method = "renderDisplayItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/ItemRenderer;renderItemInHand(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/resource/model/ModelTransformations$Type;)V"))
    private void overflowanimations$itemFramed2DOffset(final ItemFrameEntity itemFrame, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.itemFramed2D && !this.itemRenderer.isGui3d(itemFrame.getDisplayItem())) {
            GlStateManager.translatef(0.0F, 0.0F, -0.015625F);
        }
    }
}
