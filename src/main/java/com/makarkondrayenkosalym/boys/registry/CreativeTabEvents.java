package com.makarkondrayenkosalym.boys.registry;

import com.makarkondrayenkosalym.boys.BoysMod;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BoysMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class CreativeTabEvents {
    @SubscribeEvent
    public static void addCombatItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.COMBAT)) {
            event.accept(ModItems.HOMELANDER_HELMET);
            event.accept(ModItems.HOMELANDER_CHESTPLATE);
            event.accept(ModItems.HOMELANDER_LEGGINGS);
            event.accept(ModItems.HOMELANDER_BOOTS);
        }
    }

    private CreativeTabEvents() {
    }
}
