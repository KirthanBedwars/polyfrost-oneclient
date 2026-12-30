

package net.caffeinemc.mods.sodium.client.render.texture;

import net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView;
import net.caffeinemc.mods.sodium.client.render.model.SodiumQuadAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface SodiumSpriteFinder {
    /**
     * Finds the atlas sprite containing the vertex centroid of the quad.
     * Vertex centroid is essentially the mean u,v coordinate - the intent being
     * to find a point that is unambiguously inside the sprite (vs on an edge.)
     *
     * <p>Should be reliable for any convex quad or triangle. May fail for non-convex quads.
     * Note that all the above refers to u,v coordinates. Geometric vertex does not matter,
     * except to the extent it was used to determine u,v.
     */
    TextureAtlasSprite find(ModelQuadView quad);

    /**
     * Alternative to {@link #find(ModelQuadView)} when vertex centroid is already
     * known or unsuitable.  Expects normalized (0-1) coordinates on the atlas texture,
     * which should already be the case for u,v values in vanilla baked quads and in
     * {@link QuadView} after calling {@link MutableQuadView#spriteBake(Sprite, int)}.
     *
     * <p>Coordinates must be in the sprite interior for reliable results. Generally will
     * be easier to use {@link #find(ModelQuadView)} unless you know the vertex
     * centroid will somehow not be in the quad interior. This method will be slightly
     * faster if you already have the centroid or another appropriate value.
     */
    TextureAtlasSprite find(float u, float v);

    SodiumQuadAtlas getAtlas();
}