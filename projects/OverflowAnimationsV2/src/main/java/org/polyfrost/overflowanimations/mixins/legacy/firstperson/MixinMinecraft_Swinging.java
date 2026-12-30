

package org.polyfrost.overflowanimations.mixins.legacy.firstperson;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.world.level.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.packet.c2s.play.ArmSwingC2SPacket;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft_Swinging {
    @Shadow
    public LocalPlayer player;

    @Shadow
    public ClientLevel level;

    @Shadow
    public @Nullable HitResult hitResult;

    @Shadow
    public ParticleEngine particleEngine;

    @Shadow
    public MultiPlayerGameMode gameMode;

    @Shadow
    public GameRenderer gameRenderer;

    @Shadow
    private int missTime;

    // items, materials and generator types are singletons, so identity is their equality
    @SuppressWarnings("ReferenceEquality")
    @Unique
    private @Nullable Block overflowanimations$targetedBlock() {
        if (this.hitResult == null || this.hitResult.type != HitResult.Type.BLOCK) {
            return null;
        }
        final Block block = this.level.getBlockState(this.hitResult.getPos()).getBlock();
        return block.getMaterial() == Material.AIR ? null : block;
    }

    @Inject(method = "continueAttack", at = @At("HEAD"))
    private void overflowanimations$usageSwinging(final boolean holdingAttack, final CallbackInfo ci) {
        final ItemsConfigCategory items = LegacyFirstPerson.items();
        if (!OverflowAnimations.isEnabled() || !items.punchingDuringUsage.isOld() || !holdingAttack || this.missTime > 0 || !this.player.hasItemInUse()) {
            return;
        }
        final Block block = this.overflowanimations$targetedBlock();
        final boolean adventure = LegacyFirstPerson.cannotMine(this.player, block);
        if (block != null && this.hitResult != null) {
            if (items.punchingDuringUsageParticles.isOld() && !(adventure && items.disableAdventureUsageParticles)) {
                this.particleEngine.addBlockMiningParticles(this.hitResult.getPos(), this.hitResult.face);
            }
        } else if (!items.alwaysUsageSwing) {
            return;
        }
        if (!(adventure && items.disableAdventureUsageSwinging)) {
            LegacyFirstPerson.fakeSwing(this.player);
        }
    }

    @Inject(method = "startAttack", at = @At("HEAD"))
    private void overflowanimations$fakeMissPenaltySwing(final CallbackInfo ci) {
        final ItemsConfigCategory items = LegacyFirstPerson.items();
        final HitResult hitResult = this.hitResult;
        if (!OverflowAnimations.isEnabled() || this.missTime <= 0 || this.missTime > 10 || hitResult == null || !this.gameMode.hasAttackCooldown()) {
            return;
        }
        if (hitResult.type == HitResult.Type.BLOCK && this.overflowanimations$targetedBlock() == null) {
            return;
        }
        if (items.fakeMissPenaltySwing) {
            LegacyFirstPerson.fakeSwing(this.player);
        }
        if (items.fakeMissPenaltyParticles && hitResult.type == HitResult.Type.ENTITY) {
            LegacyFirstPerson.fakeAttackParticles(this.player, hitResult.entity);
        }
    }

    @WrapOperation(method = "startAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;swingArm()V"))
    private void overflowanimations$disableAdventureSwing(final LocalPlayer instance, final Operation<Void> original) {
        final Block block = this.overflowanimations$targetedBlock();
        if (OverflowAnimations.isEnabled() && LegacyFirstPerson.items().disableAdventureSwing && block != null && LegacyFirstPerson.cannotMine(instance, block)) {
            instance.networkHandler.sendPacket(new ArmSwingC2SPacket());
        } else {
            original.call(instance);
        }
    }

    @ModifyExpressionValue(method = "startUseItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isMiningBlock()Z"))
    private boolean overflowanimations$blockHitWhileMining(final boolean original) {
        return original && (!OverflowAnimations.isEnabled() || !LegacyFirstPerson.items().blockHitWhileMining);
    }

    @Inject(method = "startUseItem", at = @At("HEAD"))
    private void overflowanimations$captureUsing(final CallbackInfo ci, @Share("wasUsing") final LocalBooleanRef wasUsing) {
        wasUsing.set(this.player.hasItemInUse());
    }

    @Inject(method = "startUseItem", at = @At("TAIL"))
    private void overflowanimations$itemUseCooldownAnimation(final CallbackInfo ci, @Share("wasUsing") final LocalBooleanRef wasUsing) {
        if (OverflowAnimations.isEnabled() && !OverflowAnimationsConfig.instance().fixes.useEquipAnimation.isLegacy() && !wasUsing.get() && this.player.hasItemInUse()) {
            this.gameRenderer.itemInHandRenderer.onItemUsed();
        }
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;dropItem(Z)Lnet/minecraft/world/entity/item/ItemEntity;"))
    private void overflowanimations$dropItemSwing(final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && !LegacyFirstPerson.items().dropSwing.isLegacy() && this.player.getMainHandItem() != null) {
            LegacyFirstPerson.fakeSwing(this.player);
        }
    }
}
