package org.nattwenty.skillcraftfarming.components;

import net.minecraft.world.level.chunk.LevelChunk;

public class LastUpdatedComponent implements IntComponent {
    private final LevelChunk chunk;
    private int value = 0;

    public LastUpdatedComponent(LevelChunk chunk) {
        this.chunk = chunk;
    }

    @Override
    public int getValue() {
        return this.value;
    }
}
