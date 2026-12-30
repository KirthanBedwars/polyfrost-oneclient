

package me.lucko.spark.common.command.sender;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import me.lucko.spark.proto.SparkProtos.CommandSenderMetadata;
import net.kyori.adventure.text.Component;

import java.util.UUID;

public interface CommandSender {

    String getName();

    UUID getUniqueId();

    default boolean isPlayer() {
        return getUniqueId() != null;
    }

    void sendMessage(Component message);

    boolean hasPermission(String permission);

    default Data toData() {
        return new Data(getName(), getUniqueId());
    }

    final class Data {
        private final String name;
        private final UUID uniqueId;

        public Data(String name, UUID uniqueId) {
            this.name = name;
            this.uniqueId = uniqueId;
        }

        public String getName() {
            return this.name;
        }

        public UUID getUniqueId() {
            return this.uniqueId;
        }

        public boolean isPlayer() {
            return this.uniqueId != null;
        }

        public JsonObject serialize() {
            JsonObject user = new JsonObject();
            user.add("type", new JsonPrimitive(isPlayer() ? "player" : "other"));
            user.add("name", new JsonPrimitive(this.name));
            if (this.uniqueId != null) {
                user.add("uniqueId", new JsonPrimitive(this.uniqueId.toString()));
            }
            return user;
        }

        public CommandSenderMetadata toProto() {
            CommandSenderMetadata.Builder proto = CommandSenderMetadata.newBuilder()
                    .setType(isPlayer() ? CommandSenderMetadata.Type.PLAYER : CommandSenderMetadata.Type.OTHER)
                    .setName(this.name);

            if (this.uniqueId != null) {
                proto.setUniqueId(this.uniqueId.toString());
            }

            return proto.build();
        }

        public static CommandSender.Data deserialize(JsonElement element) {
            JsonObject userObject = element.getAsJsonObject();
            String user = userObject.get("name").getAsJsonPrimitive().getAsString();
            UUID uuid;
            if (userObject.has("uniqueId")) {
                uuid = UUID.fromString(userObject.get("uniqueId").getAsJsonPrimitive().getAsString());
            } else {
                uuid = null;
            }
            return new CommandSender.Data(user, uuid);
        }
    }

}
