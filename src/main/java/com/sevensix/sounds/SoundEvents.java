package com.sevensix.sounds;

import com.sevensix.SevensixMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class SoundEvents {
    public static final SoundEvent PULSE_HEART = register("pulse_heart");

    private static SoundEvent register(String name){
        Identifier id = Identifier.fromNamespaceAndPath(SevensixMod.MOD_ID,name);

        return Registry.register(BuiltInRegistries.SOUND_EVENT,id,SoundEvent.createVariableRangeEvent(id));
    }

}