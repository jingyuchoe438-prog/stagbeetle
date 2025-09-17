package org.examp.stagbeetle.client.renderer.entity;

import org.examp.stagbeetle.Stagbeetle;
import org.examp.stagbeetle.entity.Deerentity;
import org.examp.stagbeetle.client.model.DeerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DeerRenderer extends MobRenderer<Deerentity, DeerModel> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Stagbeetle.MOD_ID, "textures/entity/deer.png");

    public DeerRenderer(EntityRendererProvider.Context context) {
        super(context, new DeerModel(context.bakeLayer(DeerModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(Deerentity entity) {
        return TEXTURE;
    }
}