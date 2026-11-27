package com.danan.blackedition.registry;

import com.danan.blackedition.DananBlackEdition;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** Banan Oil and Danon Banan: fluid type + source + flowing (block and bucket live in ModBlocks / ModItems). */
public final class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, DananBlackEdition.MOD_ID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, DananBlackEdition.MOD_ID);

    // ---- Banan Oil
    public static final DeferredHolder<FluidType, FluidType> BANAN_OIL_TYPE = FLUID_TYPES.register("banan_oil",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.danan_black_edition.banan_oil")
                    .density(1200).viscosity(3000).temperature(300)));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> BANAN_OIL =
            FLUIDS.register("banan_oil", () -> new BaseFlowingFluid.Source(ModFluids.BANAN_OIL_PROPERTIES));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> BANAN_OIL_FLOWING =
            FLUIDS.register("flowing_banan_oil", () -> new BaseFlowingFluid.Flowing(ModFluids.BANAN_OIL_PROPERTIES));
    public static final BaseFlowingFluid.Properties BANAN_OIL_PROPERTIES =
            new BaseFlowingFluid.Properties(BANAN_OIL_TYPE, BANAN_OIL, BANAN_OIL_FLOWING)
                    .block(ModBlocks.BANAN_OIL_BLOCK)
                    .bucket(ModItems.BANAN_OIL_BUCKET)
                    .slopeFindDistance(3)
                    .levelDecreasePerBlock(2);

    // ---- Danon Banan
    public static final DeferredHolder<FluidType, FluidType> DANON_BANAN_TYPE = FLUID_TYPES.register("danon_banan",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.danan_black_edition.danon_banan")
                    .density(1100).viscosity(2000).temperature(300)));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> DANON_BANAN =
            FLUIDS.register("danon_banan", () -> new BaseFlowingFluid.Source(ModFluids.DANON_BANAN_PROPERTIES));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> DANON_BANAN_FLOWING =
            FLUIDS.register("flowing_danon_banan", () -> new BaseFlowingFluid.Flowing(ModFluids.DANON_BANAN_PROPERTIES));
    public static final BaseFlowingFluid.Properties DANON_BANAN_PROPERTIES =
            new BaseFlowingFluid.Properties(DANON_BANAN_TYPE, DANON_BANAN, DANON_BANAN_FLOWING)
                    .block(ModBlocks.DANON_BANAN_BLOCK)
                    .bucket(ModItems.DANON_BANAN_BUCKET)
                    .slopeFindDistance(3)
                    .levelDecreasePerBlock(2);

    private ModFluids() {}
}
