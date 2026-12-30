

// shares its package name with the Java mixins that implement these features
@file:Suppress("PackageNaming")

package org.polyfrost.overflowanimations.handler.server_features

import org.polyfrost.overflowanimations.util.isSingleplayer

object ServerFeatureManager {
    @JvmField
    val ENABLED_SERVER_FEATURES: HashSet<ServerFeature> = hashSetOf()

    @JvmStatic
    fun isPresent(feature: ServerFeature): Boolean {
        return !isSingleplayer() && ENABLED_SERVER_FEATURES.contains(feature)
    }
}
