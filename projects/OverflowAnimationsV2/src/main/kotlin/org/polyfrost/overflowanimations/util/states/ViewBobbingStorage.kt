

package org.polyfrost.overflowanimations.util.states

interface ViewBobbingStorage {
    // Bobbing Tilt
    fun `overflowanimations$setBobbingTilt`(bobbingTilt: Float) {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$getBobbingTilt`(): Float {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$getPreviousBobbingTilt`(): Float {
        throw UnsupportedOperationException()
    }

    // Horizontal Speed
    fun `overflowanimations$getHorizontalSpeed`(): Float {
        throw UnsupportedOperationException()
    }

    fun `overflowanimations$getPreviousHorizontalSpeed`(): Float {
        throw UnsupportedOperationException()
    }
}
