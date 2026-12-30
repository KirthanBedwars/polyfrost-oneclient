

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EntityRenderer.class)
public abstract class MixinEntityRenderer_FlameOffset {
    // the local player is compared by identity, Entity.equals compares network IDs
    @SuppressWarnings("ReferenceEquality")
    @ModifyArg(method = "renderOnFire", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/GlStateManager;translatef(FFF)V", ordinal = 1), index = 1)
    private float overflowanimations$flameOffset(final float y, @Local(argsOnly = true) final Entity entity) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.flameOffset && entity == Minecraft.getInstance().player) {
            final float scale = entity.width * 1.4F;
            return y + 1.62F * (1.0F - scale) / scale;
        }

        return y;
    }
}
