package com.contoh.pedangpetir;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TitanRenderer extends MobRenderer<TitanHampa, TitanModel> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            new ResourceLocation(PedangPetirMod.ID, "titan_hampa"), "main");
    private static final ResourceLocation KULIT = new ResourceLocation(
            PedangPetirMod.ID, "textures/entity/titan_hampa.png");

    public TitanRenderer(EntityRendererProvider.Context context) {
        super(context, new TitanModel(context.bakeLayer(LAYER)), 2.5F);
        addLayer(new EyesLayer<TitanHampa, TitanModel>(this) {
            @Override
            public RenderType renderType() {
                return RenderType.eyes(new ResourceLocation(
                        PedangPetirMod.ID, "textures/entity/titan_hampa_mata.png"));
            }
        });
    }

    @Override
    protected void scale(TitanHampa e, PoseStack pose, float partial) {
        pose.scale(3.0F, 3.0F, 3.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(TitanHampa e) {
        return KULIT;
    }
}
