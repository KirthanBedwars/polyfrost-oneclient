

package org.polyfrost.overflowanimations.handler.rendering.lighting

import com.mojang.blaze3d.platform.Lighting
import org.joml.Matrix4f
import org.joml.Vector3f
//? if >=26.2 {
import org.joml.Vector3fc
//?}
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import java.util.function.BiConsumer

object LegacyDiffuseLighting {
    private val DIFFUSE_LIGHT_0 = (Vector3f(0.2F, 1.0F, -0.7F)).normalize()
    private val DIFFUSE_LIGHT_1 = (Vector3f(-0.2F, 1.0F, 0.7F)).normalize()

    private val INVENTORY_DIFFUSE_LIGHT_0 = (Vector3f(0.2F, -1.0F, 1.0F)).normalize()
    private val INVENTORY_DIFFUSE_LIGHT_1 = (Vector3f(-0.2F, -1.0F, 0.0F)).normalize()

    @JvmStatic
    var item3dPose: Matrix4f? = null

    @JvmStatic
    var updateLightingInvoker: BiConsumer<Lighting.Entry, Lights>? = null

    @JvmStatic
    fun refresh() {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyDiffuseLighting) {
            val lights = Lights(
                checkNotNull(item3dPose).transformDirection(DIFFUSE_LIGHT_0, Vector3f()),
                checkNotNull(item3dPose).transformDirection(DIFFUSE_LIGHT_1, Vector3f())
            )
            checkNotNull(updateLightingInvoker).accept(Lighting.Entry.ENTITY_IN_UI, lights)
            checkNotNull(updateLightingInvoker).accept(Lighting.Entry.PLAYER_SKIN, lights)
        } else {
            // Vanilla Values (TODO/NOTE, Possibly a nicer way to do this?)
            checkNotNull(updateLightingInvoker).accept(
                Lighting.Entry.ENTITY_IN_UI,
                Lights(INVENTORY_DIFFUSE_LIGHT_0, INVENTORY_DIFFUSE_LIGHT_1)
            )

            val playerSkinPose = Matrix4f()
            checkNotNull(updateLightingInvoker).accept(
                Lighting.Entry.PLAYER_SKIN,
                Lights(
                    playerSkinPose.transformDirection(INVENTORY_DIFFUSE_LIGHT_0, Vector3f()),
                    playerSkinPose.transformDirection(INVENTORY_DIFFUSE_LIGHT_1, Vector3f())
                )
            )
        }
    }

    data class Lights(
        @JvmField
        //? if <26.2 {
        /*val light0: Vector3f,
        *///?} else {
        val light0: Vector3fc,
        //?}

        @JvmField
        //? if <26.2 {
        /*val light1: Vector3f
        *///?} else {
        val light1: Vector3fc
        //?}
    )
}
