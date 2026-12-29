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

    public static final RegistryObject<SoundEvent> SUIT_PIECE_EQUIP = register("suit_piece_equip");
    public static final RegistryObject<SoundEvent> SUIT_FULL_REVEAL = register("suit_full_reveal");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                new ResourceLocation(BoysMod.MOD_ID, name)
        ));
    }

    private ModSounds() {
    }
}
