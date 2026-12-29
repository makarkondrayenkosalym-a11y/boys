package com.makarkondrayenkosalym.boys.client;

import com.makarkondrayenkosalym.boys.BoysMod;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BoysMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientRenderEvents {
    @SubscribeEvent
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(skin);
            if (renderer == null) {
                continue;
            }

            // Bake a classic Steve-shaped model even for Alex players so the suit keeps one silhouette.
            renderer.addLayer(new HomelanderSkinLayer(
                    renderer, event.getEntityModels().bakeLayer(ModelLayers.PLAYER)));
            renderer.addLayer(new HomelanderCapeLayer(renderer));
        }
    }

    private ClientRenderEvents() {
    }
}
