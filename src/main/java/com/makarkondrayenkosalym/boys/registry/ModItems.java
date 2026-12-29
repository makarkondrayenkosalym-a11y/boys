package com.makarkondrayenkosalym.boys.registry;

import com.makarkondrayenkosalym.boys.BoysMod;
import com.makarkondrayenkosalym.boys.item.HomelanderArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BoysMod.MOD_ID);

    public static final RegistryObject<Item> HOMELANDER_HELMET = ITEMS.register(
            "homelander_helmet",
            () -> new ArmorItem(HomelanderArmorMaterial.INSTANCE, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1))
    );

    public static final RegistryObject<Item> HOMELANDER_CHESTPLATE = ITEMS.register(
            "homelander_chestplate",
            () -> new ArmorItem(HomelanderArmorMaterial.INSTANCE, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1))
    );

    public static final RegistryObject<Item> HOMELANDER_LEGGINGS = ITEMS.register(
            "homelander_leggings",
            () -> new ArmorItem(HomelanderArmorMaterial.INSTANCE, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1))
    );

    public static final RegistryObject<Item> HOMELANDER_BOOTS = ITEMS.register(
            "homelander_boots",
            () -> new ArmorItem(HomelanderArmorMaterial.INSTANCE, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1))
    );

    private ModItems() {
    }
}
