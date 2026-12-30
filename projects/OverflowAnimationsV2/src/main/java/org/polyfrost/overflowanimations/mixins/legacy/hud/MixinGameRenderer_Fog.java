

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.hud.VoidFog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer_Fog {
    @Unique
    private static final int GL_EYE_PLANE_ABSOLUTE_NV = 34140;

    @Shadow
    private Minecraft minecraft;

    // the local player is compared by identity, Entity.equals compares network IDs
    @SuppressWarnings("ReferenceEquality")
    @ModifyExpressionValue(method = "setupFog", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/GameRenderer;renderDistance:F", ordinal = 1))
    private float overflowanimations$voidFog(final float renderDistance, final int mode, final float tickDelta) {
        if (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().other.voidFog.hasFog() || !VoidFog.hasVoidFog(this.minecraft.level)) {
            return renderDistance;
        }
        final Entity camera = this.minecraft.getCameraEntity();
        if (camera instanceof Player player && (player.abilities.instabuild || player.isSpectator())) {
            return renderDistance;
        }
        final double eyeOffset = camera == this.minecraft.player ? camera.getEyeHeight() : 0.0;
        double depth = ((camera.getLightLevel(tickDelta) & 0xF00000) >> 20) / 16.0 + (camera.yo + (camera.y - camera.yo) * tickDelta + eyeOffset + 4.0) / 32.0;
        if (depth >= 1.0) {
            return renderDistance;
        }
        depth = Math.max(depth, 0.0);
        return Math.min(renderDistance, Math.max(100.0F * (float) (depth * depth), 5.0F));
    }

    @ModifyArg(method = "setupFog", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glFogi(II)V", remap = false), index = 1)
    private int overflowanimations$planarSkyFog(final int distanceMode, @Local(argsOnly = true, ordinal = 0) final int mode) {
        return mode == -1 && OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.planarSkyFog ? GL_EYE_PLANE_ABSOLUTE_NV : distanceMode;
    }
}
