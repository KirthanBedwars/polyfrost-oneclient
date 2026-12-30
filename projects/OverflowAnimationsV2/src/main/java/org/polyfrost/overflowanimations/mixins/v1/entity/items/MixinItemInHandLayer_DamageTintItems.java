

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ItemInHandLayer.class)
public abstract class MixinItemInHandLayer_DamageTintItems<S extends ArmedEntityRenderState, M extends EntityModel<S> & ArmedModel<S>> {
    @ModifyExpressionValue(method = "submitArmWithItem", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/texture/OverlayTexture;NO_OVERLAY:I", opcode = Opcodes.GETSTATIC))
    private int overflowanimations$damageTintItems(final int original, final S state) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.damageTintHeldItems.hasThirdPerson()) {
            return LivingEntityRenderer.getOverlayCoords(state, 0.0F);
        } else {
            return original;
        }
    }
}
