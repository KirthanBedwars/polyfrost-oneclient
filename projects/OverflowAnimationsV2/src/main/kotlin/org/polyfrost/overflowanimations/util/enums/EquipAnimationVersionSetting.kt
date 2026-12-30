

package org.polyfrost.overflowanimations.util.enums

enum class EquipAnimationVersionSetting {
    V1_7,
    V1_8,
    VANILLA,
    DISABLED;

    fun useStackForRendering() = this != VANILLA && this != DISABLED
}
