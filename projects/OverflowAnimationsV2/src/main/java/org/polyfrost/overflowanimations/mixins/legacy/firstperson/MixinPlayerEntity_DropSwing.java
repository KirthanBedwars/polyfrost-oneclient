

package org.polyfrost.overflowanimations.mixins.legacy.firstperson;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screen.game.inventory.PlayerInventoryScreen;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class MixinPlayerEntity_DropSwing {
    // the local player is compared by identity, Entity.equals compares network IDs
    @SuppressWarnings("ReferenceEquality")
    @Inject(method = "dropItem(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getEyeHeight()F"))
    private void overflowanimations$dropItemSwing(final ItemStack stack, final boolean velocityFromPlayerDirection, final boolean thrownByPlayer, final CallbackInfoReturnable<ItemEntity> cir) {
        final Player self = (Player) (Object) this;
        final ItemsConfigCategory items = LegacyFirstPerson.items();
        if (!OverflowAnimations.isEnabled() || items.dropSwing.isLegacy() || LegacyFirstPerson.closingMenu || !self.world.isClient || self != Minecraft.getInstance().player) {
            return;
        }
        final Screen screen = Minecraft.getInstance().screen;
        if (items.disableDropSwingInContainers && screen instanceof AbstractContainerScreen && !(screen instanceof PlayerInventoryScreen)) {
            return;
        }
        LegacyFirstPerson.fakeSwing(self);
    }
}
