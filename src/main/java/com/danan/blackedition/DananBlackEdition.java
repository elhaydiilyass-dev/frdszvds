package com.danan.blackedition;

import com.danan.blackedition.registry.ModBlockEntities;
import com.danan.blackedition.registry.ModBlocks;
import com.danan.blackedition.registry.ModCreativeTabs;
import com.danan.blackedition.registry.ModFluids;
import com.danan.blackedition.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@Mod(DananBlackEdition.MOD_ID)
public class DananBlackEdition {
    public static final String MOD_ID = "danan_black_edition";

    public DananBlackEdition(IEventBus modEventBus) {
        ModFluids.FLUID_TYPES.register(modEventBus);
        ModFluids.FLUIDS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);

        modEventBus.addListener(this::registerCapabilities);
    }

    /** Lets Create pipes and buckets fill the Danane Engine's fuel tank. */
    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.DANANE_ENGINE.get(),
                (engine, side) -> engine.getTank());
    }
}
