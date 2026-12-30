

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.ItemInHandRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.resource.model.ModelTransformations;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.legacy.tint.LegacyDamageTint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemInHandRenderer.class)
public abstract class MixinItemInHandRenderer_DamageTintItems {
    @WrapOperation(method = "renderInFirstPerson", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/ItemInHandRenderer;render(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/resource/model/ModelTransformations$Type;)V"))
    private void overflowanimations$tintFirstPersonItem(final ItemInHandRenderer instance, final LivingEntity entity, final ItemStack item, final ModelTransformations.Type transform, final Operation<Void> original, final float tickDelta) {
        LivingEntityRenderer<LivingEntity> renderer = null;
        if (OverflowAnimations.isEnabled() && LegacyDamageTint.config().damageTintHeldItems.hasFirstPerson()) {
            final EntityRenderer<LivingEntity> entityRenderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(entity);
            if (entityRenderer instanceof LivingEntityRenderer<LivingEntity> livingRenderer && livingRenderer.setupOverlayColor(entity, tickDelta, true)) {
                renderer = livingRenderer;
            }
        }

        original.call(instance, entity, item, transform);
        if (renderer != null) {
            renderer.tearDownOverlayColor();
        }
    }
}
