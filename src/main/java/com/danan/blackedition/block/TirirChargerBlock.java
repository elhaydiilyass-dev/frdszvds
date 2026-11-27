package com.danan.blackedition.block;

import com.danan.blackedition.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/**
 * Place directly above a Danan engine. It is a visible, separate machine
 * attachment; the engine BE detects it and doubles generated RPM.
 */
public class TirirChargerBlock extends Block {
    public static final BooleanProperty ACTIVE = BooleanProperty.create("active");

    public TirirChargerBlock(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(ACTIVE, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ACTIVE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos below = context.getClickedPos().below();
        BlockState support = context.getLevel().getBlockState(below);
        if (!support.is(ModBlocks.ROTARY_DANAN_ENGINE.get())
                && !support.is(ModBlocks.TIRIRUM_TURBINE.get())) {
            return null;
        }
        return defaultBlockState();
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos,
                                Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        if (!level.isClientSide) {
            boolean supported = level.getBlockState(pos.below()).is(ModBlocks.ROTARY_DANAN_ENGINE.get())
                    || level.getBlockState(pos.below()).is(ModBlocks.TIRIRUM_TURBINE.get());
            if (!supported) level.destroyBlock(pos, true);
            else {
                boolean active = !level.hasNeighborSignal(pos.below());
                if (state.getValue(ACTIVE) != active) level.setBlock(pos, state.setValue(ACTIVE, active), 3);
            }
        }
    }
}
