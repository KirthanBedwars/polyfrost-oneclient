

package org.polyfrost.overflowanimations.mixins.v1.gui.screen_tweaks;

import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(InventoryScreen.class)
public abstract class MixinInventoryScreen_ModifyTitlePosition extends AbstractRecipeBookScreen<InventoryMenu> {
    public MixinInventoryScreen_ModifyTitlePosition(final InventoryMenu menu, final RecipeBookComponent<?> recipeBookComponent, final Inventory playerInventory, final Component title) {
        super(menu, recipeBookComponent, playerInventory, title);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void overflowanimations$modifyTitlePosition(final Player player, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.oldCraftingSlotsPosition) {
            this.titleLabelX -= 10;
            this.titleLabelY += 8;
        }
    }
}
