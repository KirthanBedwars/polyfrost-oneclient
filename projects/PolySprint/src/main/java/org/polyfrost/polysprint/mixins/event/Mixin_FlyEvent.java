

package org.polyfrost.polysprint.mixins.event;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.player.Abilities;
import org.objectweb.asm.Opcodes;
import org.polyfrost.oneconfig.api.event.v1.EventManager;
import org.polyfrost.oneconfig.api.event.v1.events.Event;
import org.polyfrost.polysprint.client.SprintStateEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPacketListener.class)
public abstract class Mixin_FlyEvent {
    @WrapOperation(method = "handlePlayerAbilities", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/player/Abilities;flying:Z", opcode = Opcodes.PUTFIELD))
    private void polysprint$onSetFlying(Abilities instance, boolean state, Operation<Void> original) {
        boolean changed = instance.flying != state;
        original.call(instance, state);
        if (!changed) return;

        Event event;
        if (state) {
            event = new SprintStateEvent.Start(SprintStateEvent.Type.FLY);
        } else {
            event = new SprintStateEvent.End(SprintStateEvent.Type.FLY);
        }

        EventManager.INSTANCE.post(event);
    }
}
