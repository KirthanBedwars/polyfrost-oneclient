

package me.lucko.spark.sponge;

import me.lucko.spark.common.command.sender.AbstractCommandSender;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import org.spongepowered.api.command.CommandCause;
import org.spongepowered.api.service.permission.Subject;
import org.spongepowered.api.util.Identifiable;

import java.util.UUID;

public class SpongeCommandSender extends AbstractCommandSender<Subject> {
    private final CommandCause cause;
    private final Audience audience;

    public SpongeCommandSender(CommandCause cause) {
        super(cause);
        this.cause = cause;
        this.audience = cause.audience();
    }

    public <T extends Subject & Audience> SpongeCommandSender(T cause) {
        super(cause);
        this.cause = null;
        this.audience = cause;
    }

    @Override
    public String getName() {
        String name = super.delegate.friendlyIdentifier().orElse(super.delegate.identifier());
        return name.equals("console") ? "Console" : name;
    }

    @Override
    public UUID getUniqueId() {
        if (this.cause != null) {
            Identifiable identifiable = this.cause.first(Identifiable.class).orElse(null);
            if (identifiable != null) {
                return identifiable.uniqueId();
            }
        }

        try {
            return UUID.fromString(super.delegate.identifier());
        } catch (IllegalArgumentException e) {
            // ignore
        }

        return null;
    }

    @Override
    public void sendMessage(Component message) {
        this.audience.sendMessage(Identity.nil(), message);
    }

    @Override
    public boolean hasPermission(String permission) {
        return super.delegate.hasPermission(permission);
    }

    @Override
    protected Object getObjectForComparison() {
        UUID uniqueId = getUniqueId();
        if (uniqueId != null) {
            return uniqueId;
        }
        return getName();
    }
}
