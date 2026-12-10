package com.mori.durabilityalert;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MorisDurabilityAlert.MOD_ID)
public final class MorisDurabilityAlert {
    public static final String MOD_ID = "moris_durability_alert";

    public MorisDurabilityAlert(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
    }
}
