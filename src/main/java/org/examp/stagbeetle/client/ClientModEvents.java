package org.examp.stagbeetle.client;

import org.examp.stagbeetle.Stagbeetle;
import org.examp.stagbeetle.registry.ModEntities;
import org.examp.stagbeetle.client.renderer.entity.DeerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Stagbeetle.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.DEER.get(), DeerRenderer::new);
    }
}