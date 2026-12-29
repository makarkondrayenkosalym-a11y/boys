package com.makarkondrayenkosalym.boys.client;

import com.makarkondrayenkosalym.boys.BoysMod;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BoysMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientRenderEvents {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(HomelanderCapeModel.LAYER_LOCATION, HomelanderCapeModel::createLayer);
        event.registerLayerDefinition(HomelanderHairModel.LAYER_LOCATION, HomelanderHairModel::createLayer);
    }

    @SubscribeEvent
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(skin);
            if (renderer != null) {
                renderer.addLayer(new HomelanderCapeLayer(
                        renderer,
                        event.getEntityModels().bakeLayer(HomelanderCapeModel.LAYER_LOCATION)
                ));
                renderer.addLayer(new HomelanderHairLayer(
                        renderer,
                        event.getEntityModels().bakeLayer(HomelanderHairModel.LAYER_LOCATION)
                ));
            }
        }
    }

    private ClientRenderEvents() {
    }
}
