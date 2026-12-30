

package org.polyfrost.overflowanimations.util

import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.util.Mth
import net.minecraft.world.level.Level
//? if >=26.4 {
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
//?}
import kotlin.math.cos

fun ClientLevel.hasVoidFog(): Boolean {
    return !this.getLevelData().isFlat &&
        !this.dimensionType().hasCeiling() // "isDark" method from 1.7/1.8
}

//? if >=26.4 {
// vanilla has no horizon height of its own from 26.4 onwards
fun ClientLevel.getHorizonHeight(): Double = if (this.getLevelData().isFlat) {
    (if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.oldY0Height) 0 else this.minY).toDouble()
} else {
    63.0
}
//?}

fun ClientLevel.getLegacySkyDarken(): Float {
    var value = 1.0F - (Mth.cos((this.getTimeOfDay(1.0F) * (Math.PI * 2).toFloat()).toDouble()) * 2.0F + 0.2F)
    //~ if >=26.4 'Mth.clamp' -> 'Math.clamp'
    value = Math.clamp(value, 0.0F, 1.0F)
    value = 1.0F - value
    value *= 1.0F - this.getRainLevel(1.0F) * 5.0F / 16.0F
    value *= 1.0F - this.getThunderLevel(1.0F) * 5.0F / 16.0F
    return value * 0.8F + 0.2F
}

fun ClientLevel.getLegacyFixedTime(): Long? {
    if (this.dimensionType().hasFixedTime()) {
        val dimension = this.dimension()
        if (dimension == Level.NETHER) {
            return 18000L
        } else if (dimension == Level.END) {
            return 6000L
        }
    }

    return null
}

fun ClientLevel.getTimeOfDay(tickDelta: Float): Float {
    //? if <26.1 {
    /*var dayTime = this.getLegacyFixedTime() ?: this.dayTime
    *///?} else {
    var dayTime = this.getLegacyFixedTime() ?: this.overworldClockTime
    //?}
    if (dayTime == 0L) {
        dayTime = 1L // 1.8 never lets the tick time be 0
    }

    val time = Math.toIntExact(dayTime % 24000L)

    var frac = (time + tickDelta) / 24000.0F - 0.25F
    if (frac < 0.0F) {
        ++frac
    }

    if (frac > 1.0F) {
        --frac
    }

    val mul = 1.0F - ((cos(frac * Math.PI) + 1.0) / 2.0).toFloat()
    frac += (mul - frac) / 3.0F
    return frac
}
