

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

//? if >=26.3
import com.mojang.renderpearl.api.commands.RenderPass;
//? if >=26.2 {
import com.moulberry.mixinconstraints.annotations.IfModAbsent;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@IfModAbsent("ichor")
@Mixin(FeatureRenderDispatcher.PreparedFrame.class)
public abstract class MixinFeatureRenderDispatcher_PreparedFrame_HurtArmorDraws {
    @Shadow
    private FeatureFrameContext context;

    // The tint goes over trims and glint, which are all drawn by the end of the solid pass
    @Inject(method = "executeSolid", at = @At("TAIL"))
    private void overflowanimations$drawHurtOverlays(/*? if >=26.3 {*/final RenderPass renderPass, /*?}*/final CallbackInfo ci) {
        this.context.stagedVertexBuffer().overflowanimations$drawHurtOverlays(/*? if >=26.3 {*/renderPass/*?}*/);
    }
}
//?}
