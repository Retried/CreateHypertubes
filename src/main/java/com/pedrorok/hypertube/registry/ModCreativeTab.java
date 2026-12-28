package com.pedrorok.hypertube.registry;

import com.pedrorok.hypertube.HypertubeMod;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * @author Rok, Pedro Lucas nmm. Created on 21/04/2025
 * @project Create Hypertube
 */
public class ModCreativeTab {

    public static final CreativeModeTab TUBE_TAB = new CreativeModeTab(HypertubeMod.MOD_ID) {
        @Override
        public @NotNull ItemStack makeIcon() {
            return ModBlocks.HYPERTUBE.asStack();
        }
    };
}
