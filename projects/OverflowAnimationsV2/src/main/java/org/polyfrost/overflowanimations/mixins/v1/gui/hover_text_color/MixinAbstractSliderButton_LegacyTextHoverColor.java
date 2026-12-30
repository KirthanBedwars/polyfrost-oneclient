

package org.polyfrost.overflowanimations.mixins.v1.gui.hover_text_color;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(AbstractSliderButton.class)
public abstract class MixinAbstractSliderButton_LegacyTextHoverColor extends AbstractWidget {
    public MixinAbstractSliderButton_LegacyTextHoverColor(final int x, final int y, final int width, final int height, final Component message) {
        super(x, y, width, height, message);
    }

    //? if >=1.21.11 <26.1 {
    /*@WrapOperation(method = "renderWidget", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/AbstractSliderButton;getMessage()Lnet/minecraft/network/chat/Component;"))
    *///?} else {
    @WrapOperation(method = "extractWidgetRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/AbstractSliderButton;getMessage()Lnet/minecraft/network/chat/Component;"))
    //?}
    private Component overflowanimations$renderWidget$old$textColor(final AbstractSliderButton instance, final Operation<Component> original) {
        final Component component = original.call(instance);
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.legacyWidgetHoverTextColor) {
            //~ if >=26.4 'isHoveredOrFocused' -> 'isHighlighted'
            return component.copy().withColor(!this.active ? 0xA0A0A0 : (this.isHighlighted() ? 0xFFFFA0 : 0xE0E0E0));
        } else {
            return component;
        }
    }
}
