

package org.polyfrost.overflowanimations.mixins.legacy.tint;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.layer.AbstractArmorLayer;
import net.minecraft.client.render.model.Model;
import net.minecraft.client.render.platform.GLX;
import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.world.entity.LivingEntity;
import org.lwjgl.opengl.GL11;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.tint.LegacyGlint;
import org.polyfrost.overflowanimations.util.enums.ArmorGlintSetting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractArmorLayer.class)
public abstract class MixinAbstractArmorLayer_ModernArmorGlint {
    @Shadow
    @Final
    private LivingEntityRenderer<?> parent;

    @Inject(method = "renderEnchantmentGlint", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$renderModernGlint(final LivingEntity entity, final Model model, final float walkAnimationProgress, final float walkAnimationSpeed, final float tickDelta, final float bob, final float yaw, final float pitch, final float scale, final CallbackInfo ci) {
        if (!LegacyGlint.replacesArmorGlint()) {
            return;
        }

        ci.cancel();
        final boolean modern = OverflowAnimationsConfig.instance().items.armorGlint == ArmorGlintSetting.V1_19_4;
        final float strength = modern ? LegacyGlint.modernStrength() : 1.0F;
        this.parent.bindTexture(modern ? LegacyGlint.MODERN_ARMOR_TEXTURE : LegacyGlint.MODERN_ITEM_TEXTURE);
        GlStateManager.enableBlend();
        GlStateManager.depthFunc(GL11.GL_EQUAL);
        GlStateManager.depthMask(false);
        GlStateManager.disableLighting();
        GlStateManager.blendFunc(GL11.GL_SRC_COLOR, GL11.GL_ONE);
        LegacyGlint.color(LegacyGlint.armorColor(LegacyGlint.gray(strength)));
        GLX.multiTexCoord2f(GLX.GL_TEXTURE1, 240.0F, 240.0F);
        GlStateManager.matrixMode(GL11.GL_TEXTURE);
        GlStateManager.loadIdentity();
        LegacyGlint.setupModernTexturing(0.16F, modern ? LegacyGlint.modernSpeed() : 1.0);
        GlStateManager.matrixMode(GL11.GL_MODELVIEW);
        model.render(entity, walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
        GlStateManager.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.matrixMode(GL11.GL_TEXTURE);
        GlStateManager.loadIdentity();
        GlStateManager.matrixMode(GL11.GL_MODELVIEW);
        final int light = entity.isOnFire() ? 15728880 : entity.getLightLevel(tickDelta);
        GLX.multiTexCoord2f(GLX.GL_TEXTURE1, light % 65536, light >> 16);
        GlStateManager.enableLighting();
        GlStateManager.depthMask(true);
        GlStateManager.depthFunc(GL11.GL_LEQUAL);
        GlStateManager.disableBlend();
    }
}
