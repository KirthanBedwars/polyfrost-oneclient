

package org.polyfrost.overflowanimations.mixins.v1.gui.old_inventory_rendering;

// 26.4 moved slot highlights into SlotWidget, see MixinSlotWidget
//? if <26.4 {
/*import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//? if <26.1 {
/^import net.minecraft.client.gui.GuiGraphics;
^///?} else {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?}
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(AbstractContainerScreen.class)
public abstract class MixinAbstractContainerScreen {
    @Shadow
    @Nullable
    protected Slot hoveredSlot;

    //? if <26.1 {
    /^@WrapWithCondition(method = "renderContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;renderSlotHighlightBack(Lnet/minecraft/client/gui/GuiGraphics;)V"))
    private boolean overflowanimations$slotHoverStyleRendering$disableBack(final AbstractContainerScreen<?> instance, final GuiGraphics graphics) {
    ^///?} else {
    @WrapWithCondition(method = "extractContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;extractSlotHighlightBack(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"))
    private boolean overflowanimations$slotHoverStyleRendering$disableBack(final AbstractContainerScreen<?> instance, final GuiGraphicsExtractor graphics) {
    //?}
        return !OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().screen.slotHoverStyleRendering;
    }

    //? if <26.1 {
    /^@WrapOperation(method = "renderContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;renderSlotHighlightFront(Lnet/minecraft/client/gui/GuiGraphics;)V"))
    private void overflowanimations$slotHoverStyleRendering(final AbstractContainerScreen<?> instance, final GuiGraphics graphics, final Operation<Void> original) {
    ^///?} else {
    @WrapOperation(method = "extractContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;extractSlotHighlightFront(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"))
    private void overflowanimations$slotHoverStyleRendering(final AbstractContainerScreen<?> instance, final GuiGraphicsExtractor graphics, final Operation<Void> original) {
    //?}
        final Slot slot = this.hoveredSlot;
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.slotHoverStyleRendering && slot != null && slot.isHighlightable()) {
            graphics.fillGradient(slot.x, slot.y, slot.x + 16, slot.y + 16, -2130706433, -2130706433);
        } else {
            original.call(instance, graphics);
        }
    }
}
*///?}
