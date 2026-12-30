

package org.polyfrost.overflowanimations.handler.rendering

import net.minecraft.util.Mth
import net.minecraft.world.entity.Entity

object LegacyFogDarkness {
    private var prevDarkness: Float = 0.0F
    private var darkness: Float = 0.0F

    @JvmStatic
    fun tick(entity: Entity, renderDistance: Int) {
        // deprecated without a replacement, and it's the brightness curve the 1.8 fog darkness uses
        @Suppress("DEPRECATION")
        val brightness = entity.level().getLightLevelDependentMagicValue(entity.blockPosition())
        this.prevDarkness = this.darkness
        this.darkness = Mth.lerp(0.1F, this.darkness, Mth.lerp(renderDistance / 32.0F, brightness, 1.0F))
    }

    @JvmStatic
    fun getDarkness(tickDelta: Float) = Mth.lerp(tickDelta, this.prevDarkness, this.darkness)
}
