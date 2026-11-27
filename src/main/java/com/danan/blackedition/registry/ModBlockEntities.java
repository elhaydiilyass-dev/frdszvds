package com.danan.blackedition.registry;

import com.danan.blackedition.DananBlackEdition;
import com.danan.blackedition.block.entity.DananKineticEngineBlockEntity;
import com.danan.blackedition.block.entity.DananeEngineBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, DananBlackEdition.MOD_ID);

    /** Rotary Danan Engine and Tirirum Turbine (no fuel). */
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DananKineticEngineBlockEntity>>
            DANAN_KINETIC_ENGINE = BLOCK_ENTITIES.register("danan_kinetic_engine",
            () -> BlockEntityType.Builder.of(DananKineticEngineBlockEntity::new,
                    ModBlocks.ROTARY_DANAN_ENGINE.get(),
                    ModBlocks.TIRIRUM_TURBINE.get()).build(null));

    /** Danane Engine (burns Banan Oil). */
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DananeEngineBlockEntity>>
            DANANE_ENGINE = BLOCK_ENTITIES.register("danane_engine",
            () -> BlockEntityType.Builder.of(DananeEngineBlockEntity::new,
                    ModBlocks.DANANE_ENGINE.get()).build(null));

    private ModBlockEntities() {}
}
