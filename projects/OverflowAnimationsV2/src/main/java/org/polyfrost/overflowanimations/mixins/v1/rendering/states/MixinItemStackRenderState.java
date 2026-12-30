

package org.polyfrost.overflowanimations.mixins.v1.rendering.states;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.polyfrost.overflowanimations.util.states.ItemUtilityRenderState;

@Mixin(ItemStackRenderState.class)
public abstract class MixinItemStackRenderState implements ItemUtilityRenderState {
    @Unique
    private ItemStack overflowanimations$stack = ItemStack.EMPTY;

    @Override
    public ItemStack overflowanimations$getItemStack() {
        return overflowanimations$stack;
    }

    @Override
    public void overflowanimations$setItemStack(final ItemStack itemStack) {
        overflowanimations$stack = itemStack;
    }
}
