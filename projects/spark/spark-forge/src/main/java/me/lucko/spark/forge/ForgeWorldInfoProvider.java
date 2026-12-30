

package me.lucko.spark.forge;

import me.lucko.spark.minecraft.MinecraftWorldInfoProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.EntityLookup;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import net.minecraft.world.level.entity.TransientEntitySectionManager;

public class ForgeWorldInfoProvider {

    public static final class Server extends MinecraftWorldInfoProvider.Server {
        public Server(MinecraftServer server) {
            super(server);
        }

        @Override
        protected int countEntities(ServerLevel level) {
            PersistentEntitySectionManager<Entity> entityManager = level.entityManager;
            EntityLookup<Entity> entityIndex = entityManager.visibleEntityStorage;
            return entityIndex.count();
        }
    }

    public static final class Client extends MinecraftWorldInfoProvider.Client {
        public Client(Minecraft client) {
            super(client);
        }

        @Override
        protected int countEntities(ClientLevel level) {
            TransientEntitySectionManager<Entity> entityManager = level.entityStorage;
            EntityLookup<Entity> entityIndex = entityManager.entityStorage;
            return entityIndex.count();
        }

        @Override
        protected Iterable<Entity> getAllEntities(ClientLevel level) {
            return level.getEntities().getAll();
        }
    }

}
