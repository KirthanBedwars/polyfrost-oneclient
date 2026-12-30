

package org.polyfrost.overflowanimations.mixins.v1.gui.screen_tweaks;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

// TODO: Move recipe book button
@Mixin(InventoryMenu.class)
public abstract class MixinInventoryMenu_OldCraftingSlots {
    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/InventoryMenu;addCraftingGridSlots(II)V"))
    private void overflowanimations$modifyCraftingSlotsPosition(final InventoryMenu instance, final int x, final int y, final Operation<Void> original) {
        int newX = x, newY = y;
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldCraftingSlotsPosition) {
            newX -= 10;
            newY += 8;
        }

        original.call(instance, newX, newY);
    }

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/InventoryMenu;addResultSlot(Lnet/minecraft/world/entity/player/Player;II)Lnet/minecraft/world/inventory/Slot;"))
    private Slot overflowanimations$modifyCraftingResultSlotPosition(final InventoryMenu instance, final Player player, final int x, final int y, final Operation<Slot> original) {
        int newX = x, newY = y;
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldCraftingSlotsPosition) {
            newX -= 10;
            newY += 8;
        }

        return original.call(instance, player, newX, newY);
    }

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/InventoryMenu;addSlot(Lnet/minecraft/world/inventory/Slot;)Lnet/minecraft/world/inventory/Slot;", ordinal = 1))
    private Slot overflowanimations$moveOffhandSlot(final InventoryMenu instance, final Slot slot, final Operation<Slot> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldCraftingSlotsPosition) {
            slot.x += 75;
        }

        return original.call(instance, slot);
    }
}
