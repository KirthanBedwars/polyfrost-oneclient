

package org.polyfrost.overflowanimations.mixins.legacy.hud;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.widget.ListWidget;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ListWidget.class)
public abstract class MixinListWidget_CenteredLists {
    @Shadow
    protected float scrollAmount;

    @Shadow
    protected boolean centerAlongY;

    @Shadow
    public abstract int getMaxScroll();

    @WrapOperation(method = "getMaxScroll", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(II)I"))
    private int overflowanimations$allowNegativeMaxScroll(final int zero, final int maxScroll, final Operation<Integer> original) {
        return OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.centerScrollableListWidgets ? maxScroll : original.call(zero, maxScroll);
    }

    @Inject(method = "capScrolling", at = @At("HEAD"), cancellable = true)
    private void overflowanimations$legacyCapScrolling(final CallbackInfo ci) {
        if (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().screen.centerScrollableListWidgets) {
            return;
        }
        ci.cancel();
        int maxScroll = this.getMaxScroll();
        if (maxScroll < 0) {
            maxScroll = this.centerAlongY ? maxScroll / 2 : 0;
        }
        this.scrollAmount = Math.min(Math.max(this.scrollAmount, 0.0F), maxScroll);
    }
}
