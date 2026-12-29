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
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(skin);
            if (renderer == null) {
                continue;
            }

            // The skin layer is intentionally added after the vanilla armor layer:
            // a complete costume becomes one coherent player skin instead of four mismatched pieces.
            renderer.addLayer(new HomelanderSkinLayer(renderer));
            renderer.addLayer(new HomelanderCapeLayer(renderer));
        }
    }

    private ClientRenderEvents() {
    }
}
