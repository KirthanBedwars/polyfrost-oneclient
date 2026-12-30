

package org.polyfrost.overflowanimations.mixins.v1.rendering.states;

//? if >=26.3 {
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.polyfrost.overflowanimations.util.duck.FirstPersonHandsAndItemsRenderStateExt;
//?}

//? if >=26.3 {
@Mixin(FirstPersonHandsAndItemsRenderState.class)
public abstract class MixinFirstPersonHandsAndItemsRenderState implements FirstPersonHandsAndItemsRenderStateExt {
    @Unique
    private ItemStack overflowanimations$mainHandItem = ItemStack.EMPTY;
//?}

    //? if >=26.3 {
    @Override
    public ItemStack overflowanimations$getMainHandItem() {
        return this.overflowanimations$mainHandItem;
    }
    //?}

    //? if >=26.3 {
    @Override
    public void overflowanimations$setMainHandItem(final ItemStack stack) {
        this.overflowanimations$mainHandItem = stack;
    }
}
    //?}
