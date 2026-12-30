

package org.polyfrost.overflowanimations.util.enums

interface VersionToggle {
    val isLegacy: Boolean
        get() {
            val name = (this as Enum<*>).name
            //? if <=1.8.9 {
            /*return name == "V1_8" || name == "VANILLA"
            *///?} else
            return name == "V1_8"
        }
}
