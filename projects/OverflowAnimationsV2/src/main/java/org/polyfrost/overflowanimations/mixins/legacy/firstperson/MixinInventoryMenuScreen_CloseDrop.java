

package org.polyfrost.overflowanimations.mixins.legacy.firstperson;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.inventory.menu.InventoryMenu;
import net.minecraft.world.entity.player.Player;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractContainerScreen.class)
public abstract class MixinInventoryMenuScreen_CloseDrop {
    @WrapOperation(method = "removed", at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/menu/InventoryMenu;close(Lnet/minecraft/world/entity/player/Player;)V"))
    private void overflowanimations$noCloseDropSwing(final InventoryMenu menu, final Player player, final Operation<Void> original) {
        LegacyFirstPerson.closingMenu = true;
        try {
            original.call(menu, player);
        } finally {
            LegacyFirstPerson.closingMenu = false;
        }
    }
}
