

package org.polyfrost.overflowanimations.util.enums

enum class UnsneakSetting(override val isOld: Boolean) : LegacyToggle {
    LONG(true),
    MATCH_SNEAK_ANIMATION(false)
}
