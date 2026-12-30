

package org.polyfrost.overflowanimations.mixins.v1.rendering.states;

//? if >=1.21.9 <26.1 {
/*import net.minecraft.client.renderer.state.SkyRenderState;
*///?} else {
import net.minecraft.client.renderer.state.level.SkyRenderState;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.polyfrost.overflowanimations.util.states.SkyUtilityState;

@Mixin(SkyRenderState.class)
public abstract class MixinSkyRenderState implements SkyUtilityState {
    @Unique
    private double overflowanimations$height = 0.0D;

    @Override
    public double overflowanimations$getHorizonHeight() {
        return this.overflowanimations$height;
    }

    @Override
    public void overflowanimations$setHorizonHeight(final double height) {
        this.overflowanimations$height = height;
    }
}
