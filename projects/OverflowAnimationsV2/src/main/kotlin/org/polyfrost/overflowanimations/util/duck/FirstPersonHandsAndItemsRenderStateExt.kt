

package org.polyfrost.overflowanimations.util.duck

//? if >=26.3 {
import net.minecraft.world.item.ItemStack
//?}

//? if >=26.3 {
interface FirstPersonHandsAndItemsRenderStateExt {
    fun `overflowanimations$getMainHandItem`(): ItemStack {
        throw UnsupportedOperationException()
    }
//?}

    //? if >=26.3 {
    fun `overflowanimations$setMainHandItem`(stack: ItemStack) {
        throw UnsupportedOperationException()
    }
}
    //?}
