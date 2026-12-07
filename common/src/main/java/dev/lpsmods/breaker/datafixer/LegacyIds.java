package dev.lpsmods.breaker.datafixer;

import dev.lpsmods.breaker.Constants;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class LegacyIds {
    public static final List<String> BLOCKS = List.of(
        "wood_breaker_block",
        "stone_breaker_block",
        "iron_breaker_block",
        "gold_breaker_block",
        "diamond_breaker_block",
        "netherite_breaker_block"
    );
    public static final List<String> ITEMS = BLOCKS; // Block items

    public static ResourceLocation oldId(String path) {
        return ResourceLocation.fromNamespaceAndPath("breaker", path);
    }

    public static ResourceLocation newId(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }

    private LegacyIds() {}
}
