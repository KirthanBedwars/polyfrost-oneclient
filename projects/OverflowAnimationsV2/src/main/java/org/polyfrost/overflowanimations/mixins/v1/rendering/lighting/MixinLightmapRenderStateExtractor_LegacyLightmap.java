

package org.polyfrost.overflowanimations.mixins.v1.rendering.lighting;

//? if >=26.1 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapExtractor;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapState;
//?}

//? if >=26.1 {
@Mixin(LightmapRenderStateExtractor.class)
public abstract class MixinLightmapRenderStateExtractor_LegacyLightmap {
    @Shadow
    @Final
    private Minecraft minecraft;
//?}

    //? if >=26.1 {
    @Shadow
    private float blockLightFlicker;
    //?}

    //? if >=26.1 {
    @Unique
    private final LegacyLightmapExtractor overflowanimations$extractor = new LegacyLightmapExtractor();
    //?}

    //? if >=26.1 {
    @ModifyExpressionValue(method = "tick", at = @At(value = "CONSTANT", args = "floatValue=0.1"))
    private float overflowanimations$legacyLightmap$changeFlickerDifference(final float original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyLightmap) {
            return 1.0F;
        } else {
            return original;
        }
    }
    //?}

    //? if >=26.1 {
    @Inject(method = "tick", at = @At("TAIL"))
    private void overflowanimations$legacyLightmap$tick(final CallbackInfo ci) {
        this.overflowanimations$extractor.tick(this.blockLightFlicker);
    }
    //?}

    //? if >=26.1 {
    @Inject(method = "extract", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$legacyLightmap$extract(final LightmapRenderState renderState, final float tickDelta, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyLightmap) {
            final LegacyLightmapState state = new LegacyLightmapState();
            this.overflowanimations$extractor.extract(this.minecraft, state, tickDelta);
            renderState.overflowanimations$setState(state);
            ci.cancel();
        }
    }
}
    //?}
