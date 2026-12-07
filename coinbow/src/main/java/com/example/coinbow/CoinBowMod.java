package com.example.coinbow;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class CoinBowMod implements ModInitializer {
    public static final String MOD_ID = "coinbow";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModItems.init();
        ModEntities.init();
    }
}
