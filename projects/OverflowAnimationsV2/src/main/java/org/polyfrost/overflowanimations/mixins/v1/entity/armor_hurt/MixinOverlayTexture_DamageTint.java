

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

//? if >=26.4 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.polyfrost.overflowanimations.handler.rendering.RenderUtilsKt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(OverlayTexture.class)
public abstract class MixinOverlayTexture_DamageTint {
    @ModifyExpressionValue(method = "<init>", at = @At(value = "CONSTANT", args = "intValue=-1291911168"))
    private int overflowanimations$hurtTint(final int original) {
        final Integer tint = RenderUtilsKt.overlayTintOverride;
        return tint != null ? tint : original;
    }
}
//?}
