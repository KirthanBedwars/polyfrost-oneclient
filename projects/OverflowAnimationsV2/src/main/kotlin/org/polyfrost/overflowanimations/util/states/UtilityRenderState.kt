

package org.polyfrost.overflowanimations.util.states

import net.minecraft.world.entity.EntityDimensions
import net.minecraft.world.entity.HumanoidArm
import net.minecraft.world.item.ItemStack

interface UtilityRenderState {
    fun `overflowanimations$getItemHeldByArm`(humanoidArm: HumanoidArm): ItemStack {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$setItemHeldByArm`(humanoidArm: HumanoidArm, stack: ItemStack) {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$isFishing`(): Boolean {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$setFishing`() {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$isSleeping`(): Boolean {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$setSleeping`() {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$getStandingDimensions`(): EntityDimensions? {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$setStandingDimensions`(entityDimensions: EntityDimensions) {
        throw UnsupportedOperationException()
    }
}
