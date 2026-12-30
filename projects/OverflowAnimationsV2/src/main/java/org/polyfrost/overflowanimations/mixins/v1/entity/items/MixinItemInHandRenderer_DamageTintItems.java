

package org.polyfrost.overflowanimations.mixins.v1.entity.items;

//? if <26.3 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
*///?}

//? if <26.3 {
/*@Mixin(ItemInHandRenderer.class)
public abstract class MixinItemInHandRenderer_DamageTintItems {
    @ModifyExpressionValue(method = "renderItem", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/texture/OverlayTexture;NO_OVERLAY:I", opcode = Opcodes.GETSTATIC))
*///?}
//? if <26.3 {
/*private int overflowanimations$damageTintItems(final int original, final LivingEntity mob) {
*///?}
//? if <26.3 {
/*if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.damageTintHeldItems.hasFirstPerson()) {
    return OverlayTexture.pack(0, OverlayTexture.v(mob.hurtTime > 0 || mob.deathTime > 0));
} else {
    return original;
}
}
}
*///?}
