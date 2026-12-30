

package org.polyfrost.overflowanimations.mixins.v1.rendering.fog;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LightLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.LevelUtilKt;

@Mixin(FogRenderer.class)
public abstract class MixinFogRenderer_VoidFog {
    // TODO: Should only affect (DarknessFogFunction?) and Sky Fog
    // TODO: Fix minY
    @Definition(id = "renderDistance", local = @Local(type = int.class, argsOnly = true))
    @Expression("(float) (renderDistance * 16)")
    @ModifyExpressionValue(method = "setupFog", at = @At("MIXINEXTRAS:EXPRESSION"))
    private float overflowanimations$voidFog(final float original, final Camera camera, final int renderDistanceInChunks, final DeltaTracker deltaTracker, final float darkenWorldAmount, final ClientLevel level) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.voidFog.hasFog() && LevelUtilKt.hasVoidFog(level) && camera.entity() instanceof Player player && !(player.isCreative() || player.isSpectator())) {
            final double light = level.getLightEngine().getLayerListener(LightLayer.SKY).getLightValue(player.blockPosition()) / 16.0;
            final double yOffset = (Mth.lerp(deltaTracker.getGameTimeDeltaPartialTick(true), player.yo, player.getY()) + 4.0) / 32.0;
            if (light + yOffset < 1.0) {
                return Math.min(original, Math.max(100.0F * (float) Math.pow(Math.max(light, 0.0), 2), 5.0F));
            }
        }

        return original;
    }
}
