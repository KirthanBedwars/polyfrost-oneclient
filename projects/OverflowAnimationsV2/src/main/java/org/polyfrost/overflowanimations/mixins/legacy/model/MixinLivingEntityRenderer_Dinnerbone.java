

package org.polyfrost.overflowanimations.mixins.legacy.model;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.render.model.PlayerModelPart;
import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.ChatFormatting;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.MovementConfigCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer_Dinnerbone {
    @Inject(method = "applyRotation", at = @At("TAIL"))
    private void overflowanimations$dinnerbone(final LivingEntity entity, final float bob, final float bodyYaw, final float tickDelta, final CallbackInfo ci) {
        final MovementConfigCategory config = OverflowAnimationsConfig.instance().movement;
        final boolean isPlayer = entity instanceof Player;
        if (!OverflowAnimations.isEnabled() || entity.deathTime > 0 || !(config.dinnerboneModeEntities || (config.dinnerboneMode && isPlayer)) || overflowanimations$isVanillaDinnerbone(entity, isPlayer)) {
            return;
        }

        GlStateManager.translatef(0.0F, entity.height + 0.1F, 0.0F);
        GlStateManager.rotatef(180.0F, 0.0F, 0.0F, 1.0F);
    }

    @Unique
    private static boolean overflowanimations$isVanillaDinnerbone(final LivingEntity entity, final boolean isPlayer) {
        final String name = ChatFormatting.stripFormatting(entity.getName());
        return name != null && (name.equals("Dinnerbone") || name.equals("Grumm")) &&
                (!isPlayer || ((Player) entity).isModelPartVisible(PlayerModelPart.CAPE));
    }
}
