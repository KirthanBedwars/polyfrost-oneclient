package me.lucko.spark.forge;

import me.lucko.spark.common.platform.world.AbstractChunkInfo;
import me.lucko.spark.common.platform.world.CountMap;
import me.lucko.spark.common.platform.world.WorldInfoProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.world.GameRules;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraftforge.fml.relauncher.ReflectionHelper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public abstract class Forge189WorldInfoProvider implements WorldInfoProvider {

    @Override
    public Collection<DataPackInfo> pollDataPacks() {
        return Collections.emptyList();
    }

    public static final class Server extends Forge189WorldInfoProvider {
        private final MinecraftServer server;

        public Server(MinecraftServer server) {
            this.server = server;
        }

        private static String dimensionKey(WorldServer level) {
            return level.provider.getDimensionName() + " (" + level.provider.getDimensionId() + ")";
        }

        @Override
        public ChunksResult<ForgeChunkInfo> pollChunks() {
            ChunksResult<ForgeChunkInfo> data = new ChunksResult<>();

            for (WorldServer level : this.server.worldServers) {
                ArrayList<ForgeChunkInfo> list = new ArrayList<>();
                for (Chunk chunk : level.theChunkProviderServer.loadedChunks) {
                    list.add(new ForgeChunkInfo(chunk));
                }
                data.put(dimensionKey(level), list);
            }

            return data;
        }

        @Override
        public CountsResult pollCounts() {
            int players = this.server.getCurrentPlayerCount();
            int entities = 0;
            int tileEntities = 0;
            int chunks = 0;

            for (WorldServer level : this.server.worldServers) {
                entities += level.loadedEntityList.size();
                tileEntities += level.loadedTileEntityList.size();
                chunks += level.getChunkProvider().getLoadedChunkCount();
            }

            return new CountsResult(players, entities, tileEntities, chunks);
        }

        @Override
        public GameRulesResult pollGameRules() {
            GameRulesResult data = new GameRulesResult();
            GameRules defaults = new GameRules();

            for (WorldServer level : this.server.worldServers) {
                GameRules rules = level.getGameRules();
                for (String rule : rules.getRules()) {
                    data.putDefault(rule, defaults.getString(rule));
                    data.put(rule, dimensionKey(level), rules.getString(rule));
                }
            }

            return data;
        }
    }

    public static final class Client extends Forge189WorldInfoProvider {
        private final Minecraft client;

        public Client(Minecraft client) {
            this.client = client;
        }

        @Override
        public ChunksResult<ForgeChunkInfo> pollChunks() {
            WorldClient level = this.client.theWorld;
            if (level == null) {
                return null;
            }

            ChunksResult<ForgeChunkInfo> data = new ChunksResult<>();

            ArrayList<ForgeChunkInfo> list = new ArrayList<>();
            IChunkProvider provider = level.getChunkProvider();
            if (provider instanceof ChunkProviderClient) {
                List<Chunk> chunks = ReflectionHelper.getPrivateValue(ChunkProviderClient.class, (ChunkProviderClient) provider, "chunkListing", "field_73237_c");
                for (Chunk chunk : chunks) {
                    list.add(new ForgeChunkInfo(chunk));
                }
            }

            data.put(level.provider.getDimensionName(), list);

            return data;
        }

        @Override
        public CountsResult pollCounts() {
            WorldClient level = this.client.theWorld;
            if (level == null) {
                return null;
            }

            return new CountsResult(-1, level.loadedEntityList.size(), level.loadedTileEntityList.size(), level.getChunkProvider().getLoadedChunkCount());
        }

        @Override
        public GameRulesResult pollGameRules() {
            return null;
        }
    }

    static final class ForgeChunkInfo extends AbstractChunkInfo<Class<? extends Entity>> {
        private final CountMap<Class<? extends Entity>> entityCounts;

        ForgeChunkInfo(Chunk chunk) {
            super(chunk.xPosition, chunk.zPosition);

            this.entityCounts = new CountMap.Simple<>(new HashMap<>());
            for (ClassInheritanceMultiMap<Entity> entityList : chunk.getEntityLists()) {
                for (Entity entity : entityList) {
                    this.entityCounts.increment(entity.getClass());
                }
            }
        }

        @Override
        public CountMap<Class<? extends Entity>> getEntityCounts() {
            return this.entityCounts;
        }

        @Override
        public String entityTypeName(Class<? extends Entity> type) {
            return EntityList.classToStringMapping.get(type);
        }
    }

}
