package com.makarkondrayenkosalym.boys.item;

import com.makarkondrayenkosalym.boys.BoysMod;
import com.makarkondrayenkosalym.boys.registry.ModSounds;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public enum HomelanderArmorMaterial implements ArmorMaterial {
    INSTANCE;

    private static final Map<ArmorItem.Type, Integer> DURABILITY = new EnumMap<>(ArmorItem.Type.class);
    private static final Map<ArmorItem.Type, Integer> DEFENSE = new EnumMap<>(ArmorItem.Type.class);

    static {
        DURABILITY.put(ArmorItem.Type.HELMET, 455);
        DURABILITY.put(ArmorItem.Type.CHESTPLATE, 520);
        DURABILITY.put(ArmorItem.Type.LEGGINGS, 490);
        DURABILITY.put(ArmorItem.Type.BOOTS, 390);

        DEFENSE.put(ArmorItem.Type.HELMET, 3);
        DEFENSE.put(ArmorItem.Type.CHESTPLATE, 8);
        DEFENSE.put(ArmorItem.Type.LEGGINGS, 6);
        DEFENSE.put(ArmorItem.Type.BOOTS, 3);
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return DURABILITY.getOrDefault(type, 20);
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return DEFENSE.getOrDefault(type, 0);
    }

    @Override
    public int getEnchantmentValue() {
        return 18;
    }

    @Override
    public SoundEvent getEquipSound() {
        return ModSounds.SUIT_PIECE_EQUIP.get();
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.of(Items.NETHERITE_INGOT);
    }

    @Override
    public String getName() {
        return BoysMod.MOD_ID + ":homelander";
    }

    @Override
    public float getToughness() {
        return 3.0F;
    }

    @Override
    public float getKnockbackResistance() {
        return 0.20F;
    }
}
