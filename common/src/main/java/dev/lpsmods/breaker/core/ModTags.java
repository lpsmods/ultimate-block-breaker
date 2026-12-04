package dev.lpsmods.breaker.core;


import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> WOOD_BREAKER;
        public static final TagKey<Block> STONE_BREAKER;
        public static final TagKey<Block> IRON_BREAKER;
        public static final TagKey<Block> GOLD_BREAKER;
        public static final TagKey<Block> DIAMOND_BREAKER;
        public static final TagKey<Block> NETHERITE_BREAKER;

        private static TagKey<Block> tag(String name) {
            return TagKey.create(Registries.BLOCK, ModUtils.id(name));
        }

        static {
            WOOD_BREAKER = tag("wood_breaker");
            STONE_BREAKER = tag("stone_breaker");
            IRON_BREAKER = tag("iron_breaker");
            GOLD_BREAKER = tag("gold_breaker");
            DIAMOND_BREAKER = tag("diamond_breaker");
            NETHERITE_BREAKER = tag("netherite_breaker");
        }
    }
}
