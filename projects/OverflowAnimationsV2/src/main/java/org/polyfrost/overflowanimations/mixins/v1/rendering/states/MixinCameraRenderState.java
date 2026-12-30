

package org.polyfrost.overflowanimations.mixins.v1.rendering.states;

//? if >=1.21.9 <26.1 {
/*import net.minecraft.client.renderer.state.CameraRenderState;
*///?} else {
import net.minecraft.client.renderer.state.level.CameraRenderState;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.polyfrost.overflowanimations.util.states.CameraUtilityRenderState;

@Mixin(CameraRenderState.class)
public abstract class MixinCameraRenderState implements CameraUtilityRenderState {
    @Unique
    private float overflowanimations$partialTickTime = 0.0F;

    @Unique
    private float overflowanimations$oldEyeHeight = 0.0F;

    @Unique
    private float overflowanimations$eyeHeight = 0.0F;

    @Unique
    private float overflowanimations$yRot = 0.0F;

    @Unique
    private float overflowanimations$xRot = 0.0F;

    @Override
    public float overflowanimations$getPartialTickTime() {
        return this.overflowanimations$partialTickTime;
    }

    @Override
    public void overflowanimations$setPartialTickTime(final float partialTickTime) {
        this.overflowanimations$partialTickTime = partialTickTime;
    }

    @Override
    public float overflowanimations$getOldEyeHeight() {
        return this.overflowanimations$oldEyeHeight;
    }

    @Override
    public void overflowanimations$setOldEyeHeight(final float oldEyeHeight) {
        this.overflowanimations$oldEyeHeight = oldEyeHeight;
    }

    @Override
    public float overflowanimations$getEyeHeight() {
        return this.overflowanimations$eyeHeight;
    }

    @Override
    public void overflowanimations$setEyeHeight(final float eyeHeight) {
        this.overflowanimations$eyeHeight = eyeHeight;
    }

    @Override
    public float overflowanimations$getYRot() {
        return this.overflowanimations$yRot;
    }

    @Override
    public void overflowanimations$setYRot(final float yRot) {
        this.overflowanimations$yRot = yRot;
    }

    @Override
    public float overflowanimations$getXRot() {
        return this.overflowanimations$xRot;
    }

    @Override
    public void overflowanimations$setXRot(final float xRot) {
        this.overflowanimations$xRot = xRot;
    }
}
