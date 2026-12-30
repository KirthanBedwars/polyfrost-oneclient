

package org.polyfrost.overflowanimations.util.duck

//? if >=26.3 {
import net.minecraft.world.InteractionHand
import net.minecraft.world.item.component.SwingAnimation
//?}

//? if >=26.3 {
interface SwingStateExt {
    fun `overflowanimations$forceSwing`(hand: InteractionHand, animation: SwingAnimation, duration: Int) {
        throw UnsupportedOperationException()
    }

    // Mirrors vanilla SwingState.startIfAble: no swing active, or past the halfway point of the current one
    fun `overflowanimations$canStartSwing`(): Boolean {
        throw UnsupportedOperationException()
    }
}
//?}
