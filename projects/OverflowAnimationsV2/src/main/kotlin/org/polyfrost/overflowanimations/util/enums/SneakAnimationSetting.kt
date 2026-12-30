

package org.polyfrost.overflowanimations.util.enums

enum class SneakAnimationSetting {
    V1_7,
    V1_8,
    V1_13,
    VANILLA,
    V1_14;

    fun isSmooth() = this != V1_8

    fun isInstantResponse() = this != VANILLA && this != V1_14
}
