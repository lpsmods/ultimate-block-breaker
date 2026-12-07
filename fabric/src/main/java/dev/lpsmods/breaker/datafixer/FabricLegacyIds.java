package dev.lpsmods.breaker.datafixer;

import net.fabricmc.fabric.api.event.registry.FabricRegistry;
import net.minecraft.core.registries.BuiltInRegistries;

public class FabricLegacyIds {
    private FabricLegacyIds() {}

    public static void registerLegacyAliases() {
        FabricRegistry blocks = (FabricRegistry) BuiltInRegistries.BLOCK;
        FabricRegistry items = (FabricRegistry) BuiltInRegistries.ITEM;

        LegacyIds.BLOCKS.forEach(path ->
                blocks.addAlias(LegacyIds.oldId(path), LegacyIds.newId(path)));
        LegacyIds.ITEMS.forEach(path ->
                items.addAlias(LegacyIds.oldId(path), LegacyIds.newId(path)));
    }
}
