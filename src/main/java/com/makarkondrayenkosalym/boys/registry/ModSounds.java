package com.makarkondrayenkosalym.boys.registry;

import com.makarkondrayenkosalym.boys.BoysMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, BoysMod.MOD_ID);

    public static final RegistryObject<SoundEvent> SUIT_PIECE_EQUIP = SOUNDS.register(
            "suit_piece_equip",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(BoysMod.MOD_ID, "suit_piece_equip"))
    );

    public static final RegistryObject<SoundEvent> SUIT_EQUIP = SOUNDS.register(
            "suit_equip",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(BoysMod.MOD_ID, "suit_equip"))
    );

    private ModSounds() {
    }
}
