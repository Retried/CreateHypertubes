package com.pedrorok.hypertube.registry;

import com.pedrorok.hypertube.HypertubeMod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * @author Rok, Pedro Lucas nmm. Created on 26/05/2025
 * @project Create Hypertube
 */
public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, HypertubeMod.MOD_ID);


    public static final RegistryObject<SoundEvent> HYPERTUBE_SUCTION = SOUNDS.register("suction",
            () -> new SoundEvent(HypertubeMod.of("suction")));

    public static final RegistryObject<SoundEvent> TRAVELING = SOUNDS.register("traveling",
            () -> new SoundEvent(HypertubeMod.of("traveling")));

    public static final RegistryObject<SoundEvent> HYPERTUBE_ENTRANCE_OPEN = SOUNDS.register("entrance_open",
            () -> new SoundEvent(HypertubeMod.of("entrance_open")));

    public static final RegistryObject<SoundEvent> HYPERTUBE_ENTRANCE_CLOSE = SOUNDS.register("entrance_close",
            () -> new SoundEvent(HypertubeMod.of("entrance_close")));

    public static final RegistryObject<SoundEvent> CHOSE_DIRECTION = SOUNDS.register("chose_direction",
            () -> new SoundEvent(HypertubeMod.of("chose_direction")));

    public static void register(IEventBus eventBus) {
        SOUNDS.register(eventBus);
    }

}
