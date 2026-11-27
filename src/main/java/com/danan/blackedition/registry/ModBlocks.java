package com.danan.blackedition.registry;

import com.danan.blackedition.DananBlackEdition;
import com.danan.blackedition.block.DananKineticEngineBlock;
import com.danan.blackedition.block.DananeEngineBlock;
import com.danan.blackedition.block.TirirChargerBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(DananBlackEdition.MOD_ID);

    public static final DeferredBlock<Block> BANAN_ORE = BLOCKS.registerSimpleBlock("banan_ore", BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE));
    public static final DeferredBlock<Block> DEEPSLATE_BANAN_ORE = BLOCKS.registerSimpleBlock("deepslate_banan_ore", BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE));
    public static final DeferredBlock<Block> BANANIUM_BLOCK = BLOCKS.registerSimpleBlock("bananium_block", BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(5.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL));
    public static final DeferredBlock<Block> TIRIRUM = BLOCKS.registerSimpleBlock("tirirum", BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL));

    public static final DeferredBlock<DananeEngineBlock> DANANE_ENGINE = BLOCKS.registerBlock("danane_engine", DananeEngineBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(4.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL));
    public static final DeferredBlock<DananKineticEngineBlock> ROTARY_DANAN_ENGINE = BLOCKS.registerBlock("rotary_danan_engine", DananKineticEngineBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(4.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL));
    public static final DeferredBlock<TirirChargerBlock> TIRIR_CHARGER = BLOCKS.registerBlock("tirir_charger", TirirChargerBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(4.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL));
    public static final DeferredBlock<DananKineticEngineBlock> TIRIRUM_TURBINE = BLOCKS.registerBlock("tirirum_turbine", DananKineticEngineBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL));

    // Fluid blocks (the fluids themselves are in ModFluids; these are only read lazily).
    public static final DeferredBlock<LiquidBlock> BANAN_OIL_BLOCK = BLOCKS.register("banan_oil",
            () -> new LiquidBlock(ModFluids.BANAN_OIL.get(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<LiquidBlock> DANON_BANAN_BLOCK = BLOCKS.register("danon_banan",
            () -> new LiquidBlock(ModFluids.DANON_BANAN.get(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_YELLOW)));

    private ModBlocks() {}
}
