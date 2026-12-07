package dev.lpsmods.breaker;

import dev.lpsmods.breaker.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class UltimateBlockBreaker implements ModInitializer {
    
    @Override
    public void onInitialize() {
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
