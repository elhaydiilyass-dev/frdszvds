package com.danan.blackedition.block.entity;

import com.danan.blackedition.registry.ModBlockEntities;
import com.danan.blackedition.registry.ModBlocks;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Create kinetic source shared by the Danan engines.
 *
 * Create stores stress capacity PER RPM, and the number shown on goggles is
 * (capacity per RPM) x RPM. So that the goggles show exactly TOTAL_SU, the
 * per-RPM capacity returned here is TOTAL_SU / RPM.
 *
 * Rotary Danan Engine: 32 RPM. Tirirum Turbine: 64 RPM.
 * A Tirir Charger directly above doubles both RPM and total stress capacity.
 * A redstone signal stops generation.
 */
public class DananKineticEngineBlockEntity extends GeneratingKineticBlockEntity {
    /** Total stress capacity (su) shown on goggles. */
    public static final float BASE_TOTAL_SU = 16384.0F;

    public DananKineticEngineBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntities.DANAN_KINETIC_ENGINE.get(), pos, state);
    }

    protected DananKineticEngineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    /** RPM before any charger bonus. */
    protected float baseRpm() {
        return getBlockState().is(ModBlocks.TIRIRUM_TURBINE.get()) ? 64.0F : 32.0F;
    }

    /** +1 or -1: which way the shaft turns. */
    protected float rotationSign() {
        if (!getBlockState().hasProperty(DirectionalKineticBlock.FACING)) return 1.0F;
        Direction facing = getBlockState().getValue(DirectionalKineticBlock.FACING);
        return facing.getAxisDirection() == Direction.AxisDirection.NEGATIVE ? -1.0F : 1.0F;
    }

    /** True when a Tirir Charger sits directly above this engine. */
    protected boolean hasCharger() {
        return level != null && level.getBlockState(worldPosition.above()).is(ModBlocks.TIRIR_CHARGER.get());
    }

    /** True when the engine should be producing power right now. */
    protected boolean isProducing() {
        return level != null && !level.hasNeighborSignal(worldPosition);
    }

    @Override
    public float getGeneratedSpeed() {
        if (!isProducing()) return 0.0F;
        return baseRpm() * (hasCharger() ? 2.0F : 1.0F) * rotationSign();
    }

    @Override
    public float calculateAddedStressCapacity() {
        float speed = Math.abs(getGeneratedSpeed());
        float total = BASE_TOTAL_SU * (hasCharger() ? 2.0F : 1.0F);
        float capacityPerRpm = speed == 0.0F ? 0.0F : total / speed;
        lastCapacityProvided = capacityPerRpm;
        return capacityPerRpm;
    }

    @Override
    public float calculateStressApplied() {
        lastStressApplied = 0;
        return 0;
    }

    /** Server-side hook for subclasses (fuel burning). */
    protected void danaServerTick() {}

    @Override
    public void tick() {
        super.tick();
        if (level == null || level.isClientSide) return;
        danaServerTick();
        if (Math.abs(getTheoreticalSpeed() - getGeneratedSpeed()) > 0.001F) {
            updateGeneratedRotation();
        }
    }
}
