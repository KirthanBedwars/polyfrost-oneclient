

package org.polyfrost.overflowanimations.mixins.v1.gui.screen_tweaks;

import net.minecraft.client.gui.Font;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

// runs after ViaFabricPlus, which moves the line up by the same amount on servers up to 1.12.2
@Mixin(value = Font.PreparedTextBuilder.class, priority = 1100)
public abstract class MixinFontPreparedTextBuilder_FixStrikethroughStyle {
    @Unique
    private static final float overflowanimations$strikethroughOffset = 0.5F;

    @Shadow
    private float y;

    @ModifyArg(method = "accept(ILnet/minecraft/network/chat/Style;Lnet/minecraft/client/gui/font/glyphs/BakedGlyph;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/font/glyphs/EffectGlyph;createEffect(FFFFFIIF)Lnet/minecraft/client/gui/font/TextRenderable;", ordinal = 0), index = 1)
    private float overflowanimations$fixTextStrikethroughStyle$minY(final float minY) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().fixes.fixTextStrikethroughStyle) {
            return Math.min(minY, this.y + 3.5F - overflowanimations$strikethroughOffset);
        } else {
            return minY;
        }
    }

    @ModifyArg(method = "accept(ILnet/minecraft/network/chat/Style;Lnet/minecraft/client/gui/font/glyphs/BakedGlyph;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/font/glyphs/EffectGlyph;createEffect(FFFFFIIF)Lnet/minecraft/client/gui/font/TextRenderable;", ordinal = 0), index = 3)
    private float overflowanimations$fixTextStrikethroughStyle$maxY(final float maxY) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().fixes.fixTextStrikethroughStyle) {
            return Math.min(maxY, this.y + 4.5F - overflowanimations$strikethroughOffset);
        } else {
            return maxY;
        }
    }
}
