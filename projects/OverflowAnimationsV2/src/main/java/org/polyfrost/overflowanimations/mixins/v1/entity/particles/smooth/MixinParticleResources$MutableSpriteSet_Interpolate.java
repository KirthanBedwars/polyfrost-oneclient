

package org.polyfrost.overflowanimations.mixins.v1.entity.particles.smooth;

//? if >=26.1 {
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//?}

//? if >=26.1 {
import java.util.List;
//?}

//? if >=26.1 {
@Mixin(ParticleResources.MutableSpriteSet.class)
public abstract class MixinParticleResources$MutableSpriteSet_Interpolate {
    @Shadow
    private List<TextureAtlasSprite> sprites;
//?}

    //? if >=26.1 {
    @Inject(method = "get(II)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$interpolateSpriteIndex(final int age, final int lifetime, final CallbackInfoReturnable<TextureAtlasSprite> cir) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().fixes.smoothParticles) {
            final int frames = this.sprites.size() - 1;
            final float tickDelta = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false); // TODO/NOTE: Find better way to do this?
            //~ if >=26.4 'Mth.clamp' -> 'Math.clamp'
            cir.setReturnValue(this.sprites.get(Math.clamp((int) ((age + tickDelta) * ((float) frames) / lifetime), 0, frames))); // TODO/NOTE: Why do I need to clamp? Figure it out.
        }
    }
}
    //?}
