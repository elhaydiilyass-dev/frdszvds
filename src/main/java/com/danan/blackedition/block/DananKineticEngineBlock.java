package com.danan.blackedition.block;

import com.danan.blackedition.block.entity.DananKineticEngineBlockEntity;
import com.danan.blackedition.registry.ModBlockEntities;
import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class DananKineticEngineBlock extends DirectionalKineticBlock
        implements IBE<DananKineticEngineBlockEntity> {
    public DananKineticEngineBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public boolean hasShaftTowards(net.minecraft.world.level.LevelReader level, BlockPos pos,
                                   BlockState state, Direction face) {
        return face.getAxis() == state.getValue(FACING).getAxis();
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(FACING).getAxis();
    }

    @Override
    public Class<DananKineticEngineBlockEntity> getBlockEntityClass() {
        return DananKineticEngineBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends DananKineticEngineBlockEntity> getBlockEntityType() {
        return ModBlockEntities.DANAN_KINETIC_ENGINE.get();
    }
}
