

package org.polyfrost.overflowanimations.util.enums

enum class BlockHittingSetting(override val isOld: Boolean) : LegacyToggle {
    V1_7(true),
    V1_8(false)
}
