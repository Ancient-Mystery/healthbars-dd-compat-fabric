package dev.muon.healthbars_dd_compat;

import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.neoforged.fml.config.ModConfig;

public class HealthBarsDynamicDifficultyCompat implements ClientModInitializer {
    public static final String MOD_ID = "healthbars_dd_compat";

    @Override
    public void onInitializeClient() {
        ConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.CLIENT, HealthBarsDDCompatConfig.SPEC);
    }
}
