package com.contoh.pedangpetir;

import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = PedangPetirMod.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    private static final ResourceLocation KULIT = new ResourceLocation(
            PedangPetirMod.ID, "textures/entity/penjaga_hampa.png");

    @SubscribeEvent
    public static void renderer(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(PedangPetirMod.TITAN.get(), TitanRenderer::new);
        event.registerEntityRenderer(PedangPetirMod.PENJAGA.get(), context -> new ZombieRenderer(context) {
            @Override
            public ResourceLocation getTextureLocation(Zombie zombie) {
                return KULIT;
            }
        });
    }

    @SubscribeEvent
    public static void layer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(TitanRenderer.LAYER, TitanModel::buat);
    }
}
