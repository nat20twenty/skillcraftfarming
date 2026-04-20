package org.nattwenty.skillcraftfarming;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import org.nattwenty.skillcraftfarming.items.CustomBlocks;
import org.nattwenty.skillcraftfarming.crops.CropManager;
import org.nattwenty.skillcraftfarming.items.CustomItems;
import org.nattwenty.skillcraftfarming.mixin.ChunkMapAccessor;

public class Skillcraftfarming implements ModInitializer {
    public static final String MOD_ID = "skillcraftfarming";
    private static int last_day = 0;

    @Override
    public void onInitialize() {
        CustomBlocks.init();
        CustomItems.init();
        CropManager.init();

        registerCommands();
        registerChunkEvents();
    }

    public void registerCommands() {

    }

    private static void registerChunkEvents() {
        ServerWorldEvents.LOAD.register((server, world) -> {
            last_day = (int) world.getDayCount();
        });
        ServerChunkEvents.CHUNK_LOAD.register((server, chunk) -> {
            updateChunk(chunk);
        });
        ServerTickEvents.END_WORLD_TICK.register((server) -> {
            System.out.printf("Day, %s -> %s\n", last_day, server.getDayCount());
            if (server.getDayCount() > last_day) {
                Long2ObjectLinkedOpenHashMap<ChunkHolder> hm = ((ChunkMapAccessor) server.getLevel().getChunkSource().chunkMap).getVisibleChunks().clone();
                for (long l : hm.keySet()) {
                    int x = (int)l;
                    int z = (int)(l >> 32);
                    LevelChunk chunk = server.getChunk(x, z);
                    updateChunk(chunk);
                }
                last_day =  (int) server.getDayCount();
            }
        });
    }

    public static void updateChunk(LevelChunk chunk) {

    }
}
