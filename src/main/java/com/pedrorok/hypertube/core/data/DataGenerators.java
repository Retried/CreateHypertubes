package com.pedrorok.hypertube.core.data;


import com.pedrorok.hypertube.HypertubeMod;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * @author Rok, Pedro Lucas nmm. Created on 05/06/2025
 * @project Create Hypertube
 */
@Mod.EventBusSubscriber(modid = HypertubeMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();

        generator.addProvider(event.includeServer(), new HypertubeRecipeGen(generator));
        //event.getGenerator().addProvider(true, HypertubeMod.get().setDataProvider(new RegistrateDataProvider(HypertubeMod.get(), HypertubeMod.MOD_ID, event)));
    }
}