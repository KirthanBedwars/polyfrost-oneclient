

package org.polyfrost.overflowanimations.util.enums

enum class DroppedItemsSetting(override val isOld: Boolean) : LegacyToggle {
    FLAT(true),
    MODEL(false),
    MODEL_FACING_CAMERA(false),
    ;

    val facesCamera: Boolean
        get() = this != MODEL
}
