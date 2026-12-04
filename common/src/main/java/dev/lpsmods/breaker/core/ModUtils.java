package dev.lpsmods.breaker.core;

import dev.lpsmods.breaker.Constants;
import net.minecraft.resources.ResourceLocation;

/**
 * Author: legopitstop
 **/
public class ModUtils {
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }
}
