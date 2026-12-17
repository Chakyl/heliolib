package io.github.chakyl.heliolib.blockentity;

import io.github.chakyl.heliolib.HelioLib;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public interface TickingEntityBlock extends EntityBlock {

    @Override
    @SuppressWarnings({ "rawtypes", "unchecked" })
    default <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> type) {
        if (type instanceof TickingBlockEntityType tickType) return tickType.getTicker(pLevel.isClientSide);
        HelioLib.LOGGER.error("##############################");
        HelioLib.LOGGER.error("A Block {} with BlockEntityType {} has subscribed as a TickingEntityBlock but is not using TickingBlockEntityType!", BuiltInRegistries.BLOCK.getKey(pState.getBlock()), BlockEntityType.getKey(type));
        HelioLib.LOGGER.error("##############################");
        return null;
    }

}