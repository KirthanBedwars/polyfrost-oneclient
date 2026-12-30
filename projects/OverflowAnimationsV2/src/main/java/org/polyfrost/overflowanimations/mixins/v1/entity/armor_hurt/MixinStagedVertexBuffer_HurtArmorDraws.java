

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

//? if >=26.3
import com.mojang.renderpearl.api.commands.RenderPass;
//? if >=26.2 {
import com.moulberry.mixinconstraints.annotations.IfModAbsent;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.HurtArmorDraws;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsRenderTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@IfModAbsent("ichor")
@Mixin(StagedVertexBuffer.class)
public abstract class MixinStagedVertexBuffer_HurtArmorDraws implements HurtArmorDraws {
    @Unique
    private final Map<StagedVertexBuffer.Draw, PreparedRenderType> overflowanimations$hurtArmor = new LinkedHashMap<>();

    @Shadow
    public abstract StagedVertexBuffer.ExecuteInfo getExecuteInfo(StagedVertexBuffer.Draw draw);

    @Override
    public void overflowanimations$addHurtArmor(final StagedVertexBuffer.Draw draw) {
        this.overflowanimations$hurtArmor.put(draw, OverflowAnimationsRenderTypes.SHARED_ARMOR_HURT_OVERLAY.prepare());
    }

    @Override
    public void overflowanimations$drawHurtOverlays(/*? if >=26.3 {*/final RenderPass renderPass/*?}*/) {
        this.overflowanimations$hurtArmor.forEach((draw, overlay) -> {
            final StagedVertexBuffer.ExecuteInfo info = this.getExecuteInfo(draw);
            if (info != null) {
                overlay.drawFromBuffer(info/*? if >=26.3 {*/, renderPass/*?}*/);
            }
        });
    }

    @Inject(method = "endDraw", at = @At("TAIL"))
    private void overflowanimations$clearHurtArmor(final CallbackInfo ci) {
        this.overflowanimations$hurtArmor.clear();
    }
}
//?}
