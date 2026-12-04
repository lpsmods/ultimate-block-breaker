package dev.lpsmods.breaker.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.breaker.Constants;
import dev.lpsmods.breaker.block.BreakerBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

@RegistryContainer
public class ModBlocks {
    public static final RegistryEntry<Block> WOOD_BREAKER_BLOCK;
    public static final RegistryEntry<Block> STONE_BREAKER_BLOCK;
    public static final RegistryEntry<Block> IRON_BREAKER_BLOCK;
    public static final RegistryEntry<Block> GOLD_BREAKER_BLOCK;
    public static final RegistryEntry<Block> DIAMOND_BREAKER_BLOCK;
    public static final RegistryEntry<Block> NETHERITE_BREAKER_BLOCK;

    private static RegistryEntry<Block> createBlockItem(String name, Supplier<Block> block) {
        return RegistryEntry.blockWithItem(ModUtils.id(name), block);
    }

    private static RegistryEntry<Block> createBreakerBlock(String name) {
        return createBlockItem(name, () -> new BreakerBlock(BlockBehaviour.Properties.of()));
    }

    static {
//        WOOD_BREAKER_BLOCK = createBreakerBlock("wood_breaker_block", ModBlockTags.WOOD_BREAKER, 11);
//        STONE_BREAKER_BLOCK = createBreakerBlock("stone_breaker_block", ModBlockTags.STONE_BREAKER,9);
//        IRON_BREAKER_BLOCK = createBreakerBlock("iron_breaker_block", ModBlockTags.IRON_BREAKER,7);
//        GOLD_BREAKER_BLOCK = createBreakerBlock("gold_breaker_block", ModBlockTags.GOLD_BREAKER,5);
//        DIAMOND_BREAKER_BLOCK = createBreakerBlock("diamond_breaker_block", ModBlockTags.DIAMOND_BREAKER,3);
//        NETHERITE_BREAKER_BLOCK = createBreakerBlock("netherite_breaker_block", ModBlockTags.NETHERITE_BREAKER,1);
        WOOD_BREAKER_BLOCK = createBreakerBlock("wood_breaker_block");
        STONE_BREAKER_BLOCK = createBreakerBlock("stone_breaker_block");
        IRON_BREAKER_BLOCK = createBreakerBlock("iron_breaker_block");
        GOLD_BREAKER_BLOCK = createBreakerBlock("gold_breaker_block");
        DIAMOND_BREAKER_BLOCK = createBreakerBlock("diamond_breaker_block");
        NETHERITE_BREAKER_BLOCK = createBreakerBlock("netherite_breaker_block");
    }
}
