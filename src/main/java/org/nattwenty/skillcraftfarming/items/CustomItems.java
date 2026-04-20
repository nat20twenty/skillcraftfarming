package org.nattwenty.skillcraftfarming.items;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.nattwenty.skillcraftfarming.Skillcraftfarming;

public class CustomItems {
    private CustomItems() {}

    public static final ResourceKey<CreativeModeTab> FARMING_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Skillcraftfarming.MOD_ID, "creative_tab")
    );

    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = CreativeModeTab.builder(CreativeModeTab.Row.TOP, CreativeModeTabs.allTabs().size())
            .icon(() -> new ItemStack(Items.WHEAT))
            .title(Component.translatable("skillcraft.creative-tab.skillcraftfarming"))
            .displayItems((params, output) -> {
                output.accept(CustomBlocks.SOIL_BLOCK);
            })
            .build();

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, FARMING_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
    }
}
