

package org.polyfrost.overflowanimations.mixins.v1.gui.old_inventory_rendering;

//? if >=26.4 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.resources.Identifier;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SlotWidget.class)
public abstract class MixinSlotWidget {
    @Shadow
    @Final
    protected static Identifier SLOT_HIGHLIGHT_FRONT_SPRITE;

    @WrapOperation(method = "extractSlotHighlight", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void overflowanimations$slotHoverStyleRendering(final GuiGraphicsExtractor graphics, final GuiPipeline pipeline, final Identifier sprite, final int x, final int y, final int width, final int height, final Operation<Void> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.slotHoverStyleRendering) {
            // the legacy highlight only covers the slot itself, on top of its item
            if (sprite.equals(SLOT_HIGHLIGHT_FRONT_SPRITE)) {
                graphics.fillGradient(x + 4, y + 4, x + 20, y + 20, -2130706433, -2130706433);
            }
        } else {
            original.call(graphics, pipeline, sprite, x, y, width, height);
        }
    }
}
//?}
