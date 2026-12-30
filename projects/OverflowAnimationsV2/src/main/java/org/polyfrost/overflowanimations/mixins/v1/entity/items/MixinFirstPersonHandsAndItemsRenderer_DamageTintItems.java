

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

//? if >=26.3 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//?}

//? if >=26.3 {
@Mixin(FirstPersonHandsAndItemsRenderer.class)
public abstract class MixinFirstPersonHandsAndItemsRenderer_DamageTintItems {
    @ModifyExpressionValue(method = "submitArmWithItem", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/texture/OverlayTexture;NO_OVERLAY:I", opcode = Opcodes.GETSTATIC))
    private int overflowanimations$damageTintItems(final int original, final PlayerRenderState playerState) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.damageTintHeldItems.hasFirstPerson() && playerState.avatarRenderState != null) {
            return OverlayTexture.pack(0, OverlayTexture.v(playerState.avatarRenderState.hasRedOverlay));
        } else {
            return original;
        }
    }
}
//?}
