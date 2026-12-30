

package net.caffeinemc.mods.sodium.client.render.helper;

import net.caffeinemc.mods.sodium.api.util.ColorABGR;
import net.caffeinemc.mods.sodium.api.util.ColorARGB;

/**
 * Static routines of general utility for renderer implementations.
 * Renderers are not required to use these helpers, but they were
 * designed to be usable without the default renderer.
 */
public abstract class ColorHelper {
    public static int maxBrightness(int b0, int b1) {
        return  Math.max(b0 & 0x0000FFFF, b1 & 0x0000FFFF) |
                Math.max(b0 & 0xFFFF0000, b1 & 0xFFFF0000);
    }

    /*
    Renderer color format: ARGB (0xAARRGGBB)
    Vanilla color format (little endian): ABGR (0xAABBGGRR)
    Vanilla color format (big endian): RGBA (0xRRGGBBAA)

    Why does the vanilla color format change based on endianness?
    See VertexConsumer#quad. Quad data is loaded as integers into
    a native byte order buffer. Color is read directly from bytes
    12, 13, 14 of each vertex. A different byte order will yield
    different results.

    The renderer always uses ARGB because the API color methods
    always consume and return ARGB. Vanilla block and item colors
    also use ARGB.
     */

    /**
     * Converts from ARGB color to ABGR color. The result will be in the platform's native byte order.
     */
    public static int toVanillaColor(int color) {
        return ColorABGR.toNativeByteOrder(ColorARGB.toABGR(color));
    }

    /**
     * Converts from ABGR color to ARGB color. The input should be in the platform's native byte order.
     */
    public static int fromVanillaColor(int color) {
        return ColorARGB.fromABGR(ColorABGR.fromNativeByteOrder(color));
    }

    /**
     * Makes the alpha component of an A___ (ARGB or ABGR) color opaque if it is transparent.
     *
     * @param color the color
     * @return the color with the alpha component made opaque if it was previously zero.
     */
    public static int makeOpaqueIfTransparent(int color) {
        return (color & 0xFF000000) == 0 ? color | 0xFF000000 : color;
    }
}
