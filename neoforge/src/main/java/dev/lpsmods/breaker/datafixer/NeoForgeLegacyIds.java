package dev.lpsmods.breaker.datafixer;

import dev.lpsmods.breaker.Constants;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NeoForgeLegacyIds {
    public static void registerLegacyAliases(IEventBus eventBus) {
        var blocks = DeferredRegister.createBlocks(Constants.MOD_ID);
        var items = DeferredRegister.createItems(Constants.MOD_ID);

        LegacyIds.BLOCKS.forEach(path ->
                blocks.addAlias(LegacyIds.oldId(path), LegacyIds.newId(path)));

        LegacyIds.ITEMS.forEach(path ->
                items.addAlias(LegacyIds.oldId(path), LegacyIds.newId(path)));

        blocks.register(eventBus);
        items.register(eventBus);
    }
}
