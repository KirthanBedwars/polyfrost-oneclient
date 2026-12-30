

package org.polyfrost.overflowanimations.handler.rendering.pipeline

//? if >=26.3
import com.mojang.renderpearl.api.commands.RenderPass
//? if >=26.2 {
import net.minecraft.client.renderer.StagedVertexBuffer

/**
 * Hurt armor draws staged this frame, drawn a second time with the tint instead of building every model twice.
 */
interface HurtArmorDraws {
    fun `overflowanimations$addHurtArmor`(draw: StagedVertexBuffer.Draw) {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$drawHurtOverlays`(/*? if >=26.3 {*/renderPass: RenderPass/*?}*/) {
        throw UnsupportedOperationException()
    }
}
//?}
