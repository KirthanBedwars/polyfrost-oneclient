

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.GameRenderer;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer_BlockOutline {
    @ModifyExpressionValue(method = "shouldRenderBlockOutline", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/player/Abilities;canModifyWorld:Z"))
    private boolean overflowanimations$persistentBlockOutline(final boolean canModifyWorld) {
        return canModifyWorld || (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.persistentBlockOutline);
    }
}
