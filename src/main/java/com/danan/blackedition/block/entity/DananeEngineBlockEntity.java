package com.danan.blackedition.block.entity;

import com.danan.blackedition.registry.ModBlockEntities;
import com.danan.blackedition.registry.ModFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

/**
 * Danane Engine: burns Banan Oil from its internal tank and produces
 * BASE_TOTAL_SU (16,384 su) of stress capacity while running.
 * Stops when out of fuel or when it gets a redstone signal.
 */
public class DananeEngineBlockEntity extends DananKineticEngineBlockEntity {
    public static final int TANK_CAPACITY_MB = 8000;
    /** Fuel burned per second of running (tweak to taste). */
    public static final int BURN_MB_PER_SECOND = 10;
    private static final float RPM = 32.0F;

    private int burnTimer;

    private final FluidTank tank = new FluidTank(TANK_CAPACITY_MB,
            stack -> stack.getFluid().isSame(ModFluids.BANAN_OIL.get())) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            if (level != null && !level.isClientSide) sendData();
        }
    };

    public DananeEngineBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DANANE_ENGINE.get(), pos, state);
    }

    public FluidTank getTank() {
        return tank;
    }

    @Override
    protected float baseRpm() {
        return RPM;
    }

    @Override
    protected float rotationSign() {
        return 1.0F;
    }

    /** The Tirir Charger only fits the rotary engine and the turbine. */
    @Override
    protected boolean hasCharger() {
        return false;
    }

    @Override
    protected boolean isProducing() {
        return super.isProducing() && tank.getFluidAmount() >= BURN_MB_PER_SECOND;
    }

    @Override
    protected void danaServerTick() {
        if (isProducing()) {
            burnTimer++;
            if (burnTimer >= 20) {
                burnTimer = 0;
                tank.drain(BURN_MB_PER_SECOND, IFluidHandler.FluidAction.EXECUTE);
            }
        } else {
            burnTimer = 0;
        }
    }

    @Override
    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(compound, registries, clientPacket);
        compound.putInt("FuelAmount", tank.getFluidAmount());
    }

    @Override
    public void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(compound, registries, clientPacket);
        int amount = compound.getInt("FuelAmount");
        tank.setFluid(amount > 0 ? new FluidStack(ModFluids.BANAN_OIL.get(), amount) : FluidStack.EMPTY);
    }
}
