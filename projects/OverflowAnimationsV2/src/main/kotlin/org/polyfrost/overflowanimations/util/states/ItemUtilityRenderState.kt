

package org.polyfrost.overflowanimations.util.states

import net.minecraft.world.item.ItemStack

interface ItemUtilityRenderState {
    fun `overflowanimations$getItemStack`(): ItemStack {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$setItemStack`(itemStack: ItemStack) {
        throw UnsupportedOperationException()
    }
}
