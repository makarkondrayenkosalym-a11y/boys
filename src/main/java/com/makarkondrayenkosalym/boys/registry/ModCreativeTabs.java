package com.makarkondrayenkosalym.boys.registry;

import com.makarkondrayenkosalym.boys.BoysMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BoysMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> THE_BOYS = TABS.register(
            "the_boys",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.boys.the_boys"))
                    .icon(() -> new ItemStack(ModItems.HOMELANDER_CHESTPLATE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.HOMELANDER_HELMET.get());
                        output.accept(ModItems.HOMELANDER_CHESTPLATE.get());
                        output.accept(ModItems.HOMELANDER_LEGGINGS.get());
                        output.accept(ModItems.HOMELANDER_BOOTS.get());
                    })
                    .build()
    );

    private ModCreativeTabs() {
    }
}
