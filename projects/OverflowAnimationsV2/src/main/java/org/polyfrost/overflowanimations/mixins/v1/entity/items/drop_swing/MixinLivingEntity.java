

package org.polyfrost.overflowanimations.mixins.v1.entity.items.drop_swing;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
//? if >=26.3 {
import net.minecraft.world.item.component.SwingAnimation;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.SwingUtilKt;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {
    //? if <26.3 {
    /*@WrapOperation(method = "drop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;swing(Lnet/minecraft/world/InteractionHand;)V"))
    private void overflowanimations$swingOnDropInventory(final LivingEntity instance, final InteractionHand hand, final Operation<Void> original) {
    *///?} else {
    @WrapOperation(method = "drop", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;swing(Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/component/SwingAnimation;Z)Z"))
    private boolean overflowanimations$swingOnDropInventory(final LivingEntity instance, final InteractionHand hand, final SwingAnimation animation, final boolean sendToSwingingEntity, final Operation<Boolean> original) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.dropSwing.isLegacy() && instance instanceof LocalPlayer localPlayer) {
            //? if <26.3 {
            /*SwingUtilKt.sendSwingPacket(localPlayer, hand);
            *///?} else {
            return SwingUtilKt.sendSwingPacket(localPlayer, hand, animation);
            //?}
        } else {
            //? if <26.3 {
            /*original.call(instance, hand);
            *///?} else {
            return original.call(instance, hand, animation, sendToSwingingEntity);
            //?}
        }
    }
}
