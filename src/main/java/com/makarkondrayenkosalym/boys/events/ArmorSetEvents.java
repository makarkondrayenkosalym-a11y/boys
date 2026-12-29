package com.makarkondrayenkosalym.boys.events;

import com.makarkondrayenkosalym.boys.BoysMod;
import com.makarkondrayenkosalym.boys.registry.ModItems;
import com.makarkondrayenkosalym.boys.registry.ModSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BoysMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ArmorSetEvents {
    private static final String SET_FLAG = BoysMod.MOD_ID + ".homelander_set_equipped";

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if (event.phase != TickEvent.Phase.END || player.level().isClientSide) {
            return;
        }

        boolean wearingFullSet =
                player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.HOMELANDER_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.HOMELANDER_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.HOMELANDER_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.HOMELANDER_BOOTS.get());

        CompoundTag persistentData = player.getPersistentData();
        boolean wasWearingFullSet = persistentData.getBoolean(SET_FLAG);

        if (wearingFullSet && !wasWearingFullSet) {
            float pitch = 0.96F + player.getRandom().nextFloat() * 0.08F;
            player.level().playSound(
                    null,
                    player.blockPosition(),
                    ModSounds.SUIT_EQUIP.get(),
                    SoundSource.PLAYERS,
                    0.85F,
                    pitch
            );
        }

        persistentData.putBoolean(SET_FLAG, wearingFullSet);
    }

    private ArmorSetEvents() {
    }
}
