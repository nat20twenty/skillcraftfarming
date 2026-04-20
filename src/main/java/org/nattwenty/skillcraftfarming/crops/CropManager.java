package org.nattwenty.skillcraftfarming.crops;

import net.minecraft.world.level.chunk.LevelChunk;
import sereneseasons.api.season.Season;

import java.util.HashMap;
import java.util.List;

public class CropManager {
    private static HashMap<String, CropData> crops;
    private CropManager() {}

    public static void init() {
        crops = new HashMap<>();
    }

    private static void register(String crop_name, int crop_lifetime, List<Season> seasons) {
        crops.put(crop_name, new CropData(crop_lifetime, seasons));
    }

    public static boolean isCrop(String name) {
        return crops.containsKey(name);
    }

    public static void updateChunk(LevelChunk chunk) {
        int day = (int) chunk.getLevel().getGameTime() / 24000;
    }
}
