

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import org.polyfrost.lint.annotations.AllowInjector;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.render.entity.ProjectileRenderer;
import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.client.resource.model.ModelTransformations;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.legacy.entity.LegacyItemRendering;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ProjectileRenderer.class)
public abstract class MixinProjectileRenderer_FireballModel extends EntityRenderer<ProjectileEntity> {
    protected MixinProjectileRenderer_FireballModel(final EntityRenderDispatcher dispatcher) {
        super(dispatcher);
    }

    @AllowInjector.CancellableInject(reason = "Draws its own model after vanilla's transform setup and must skip the rest of vanilla's render")
    @Inject(method = "render(Lnet/minecraft/entity/projectile/ProjectileEntity;DDDFF)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlStateManager;scalef(FFF)V", shift = At.Shift.AFTER), cancellable = true)
    private void overflowanimations$fireballModel(final ProjectileEntity entity, final double dx, final double dy, final double dz, final float yaw, final float tickDelta, final CallbackInfo ci) {
        if (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.fireballModel) {
            return;
        }

        GlStateManager.scalef(1.5F, 1.5F, 1.5F);
        GlStateManager.rotatef(180.0F - this.dispatcher.cameraYaw, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotatef(-this.dispatcher.cameraPitch, 1.0F, 0.0F, 0.0F);
        GlStateManager.translatef(0.0F, 0.125F, 0.0F);
        overflowanimations$fireballTransforms();
        Minecraft.getInstance().getItemRenderer().renderItemInHand(new ItemStack(Items.FIRE_CHARGE), ModelTransformations.Type.GROUND);
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.render(entity, dx, dy, dz, yaw, tickDelta);
        ci.cancel();
    }

    @Inject(method = "render(Lnet/minecraft/entity/projectile/ProjectileEntity;DDDFF)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/BufferBuilder;begin(ILnet/minecraft/client/render/vertex/VertexFormat;)V"))
    private void overflowanimations$fireballSpriteTransforms(final CallbackInfo ci) {
        if (!OverflowAnimations.isEnabled()) {
            return;
        }
        overflowanimations$fireballTransforms();
    }

    @Unique
    private static void overflowanimations$fireballTransforms() {
        final ItemsConfigCategory items = OverflowAnimationsConfig.instance().items;
        LegacyItemRendering.applyTransform(items.fireballPositionX, items.fireballPositionY, items.fireballPositionZ, items.fireballRotationX, items.fireballRotationY, items.fireballRotationZ, items.fireballScale);
    }
}
