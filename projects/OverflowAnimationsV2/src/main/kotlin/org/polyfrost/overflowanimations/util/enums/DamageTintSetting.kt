

package org.polyfrost.overflowanimations.util.enums

enum class DamageTintSetting(private val colorGetter: (brightness: Float) -> Int) {
    V1_7({ brightness -> argb(0.6F, brightness, 0.0F, 0.0F) }),
    V1_8_ORANGE_MARSHALL(argb(0.5F, 1.0F, 0.0F, 0.0F)),
    VANILLA(-1);

    constructor(color: Int) : this({ color })

    fun getColor(brightness: Float) = this.colorGetter(brightness)
}

private fun argb(alpha: Float, red: Float, green: Float, blue: Float) =
    ((alpha * 255.0F).toInt() shl 24) or ((red * 255.0F).toInt() shl 16) or ((green * 255.0F).toInt() shl 8) or (blue * 255.0F).toInt()
