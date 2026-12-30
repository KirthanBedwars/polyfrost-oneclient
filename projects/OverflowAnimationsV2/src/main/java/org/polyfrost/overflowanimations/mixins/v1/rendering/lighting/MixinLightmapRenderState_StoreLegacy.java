

package org.polyfrost.overflowanimations.mixins.v1.rendering.lighting;

//? if >=26.1 {
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapState;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LightmapStateExtension;
//?}

//? if >=26.1 {
@Mixin(LightmapRenderState.class)
public abstract class MixinLightmapRenderState_StoreLegacy implements LightmapStateExtension {
    @Unique
    private @Nullable LegacyLightmapState overflowanimations$legacyState;
//?}

    //? if >=26.1 {
    @Override
    public @Nullable LegacyLightmapState overflowanimations$getState() {
        return this.overflowanimations$legacyState;
    }
    //?}

    //? if >=26.1 {
    @Override
    public void overflowanimations$setState(final LegacyLightmapState state) {
        this.overflowanimations$legacyState = state;
    }
}
    //?}
