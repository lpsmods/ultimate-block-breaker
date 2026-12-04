package dev.lpsmods.breaker.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.breaker.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

@RegistryContainer
public class ModCreativeModeTabs {
    public static final RegistryEntry<CreativeModeTab> MAIN;

    static {
        MAIN = RegistryEntry.creativeModeTab(ModUtils.id("main"), builder ->  {
            builder.title(Component.translatable("itemGroup."+Constants.MOD_ID));
            builder.icon(() -> new ItemStack(ModBlocks.DIAMOND_BREAKER_BLOCK.get()));
            builder.displayItems((CreativeModeTab.ItemDisplayParameters params, CreativeModeTab.Output out) -> {
                out.accept(ModBlocks.WOOD_BREAKER_BLOCK.get());
                out.accept(ModBlocks.STONE_BREAKER_BLOCK.get());
                out.accept(ModBlocks.IRON_BREAKER_BLOCK.get());
                out.accept(ModBlocks.GOLD_BREAKER_BLOCK.get());
                out.accept(ModBlocks.DIAMOND_BREAKER_BLOCK.get());
                out.accept(ModBlocks.NETHERITE_BREAKER_BLOCK.get());
            });
        });
    }
}
