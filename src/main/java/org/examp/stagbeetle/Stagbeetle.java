package org.examp.stagbeetle;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import org.examp.stagbeetle.Config.Config;
import org.examp.stagbeetle.registry.ModEntities;
import org.examp.stagbeetle.registry.Moditems;
import org.examp.stagbeetle.client.ClientModEvents;

@Mod(Stagbeetle.MOD_ID)
public class Stagbeetle {
    public static final String MOD_ID = "stagbeetle";

    public Stagbeetle() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        Moditems.ITEMS.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus);
        modEventBus.register(ClientModEvents.class);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.COMMON_SPEC);
    }
}