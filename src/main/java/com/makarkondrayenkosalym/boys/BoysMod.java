package com.makarkondrayenkosalym.boys;

import com.makarkondrayenkosalym.boys.registry.ModCreativeTabs;
import com.makarkondrayenkosalym.boys.registry.ModItems;
import com.makarkondrayenkosalym.boys.registry.ModSounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(BoysMod.MOD_ID)
public final class BoysMod {
    public static final String MOD_ID = "boys";

    public BoysMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModSounds.SOUNDS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
    }
}
