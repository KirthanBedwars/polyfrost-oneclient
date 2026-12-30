

package org.polyfrost.overflowanimations.handler.config.category

import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle

interface Category {
    fun bundle(): EntryBundle

    companion object {
        //? if <=1.8.9 {
        /*const val LEGACY = true
        *///?} else
        const val LEGACY = false
    }
}
