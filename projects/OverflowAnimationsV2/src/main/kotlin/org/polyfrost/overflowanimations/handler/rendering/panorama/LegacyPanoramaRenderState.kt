

package org.polyfrost.overflowanimations.handler.rendering.panorama

import org.joml.Matrix3x2f

data class LegacyPanoramaRenderState(val pose: Matrix3x2f, val width: Int, val height: Int, val spin: Float)
