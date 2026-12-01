package com.shadowstudios.industries.api.energy;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public interface EnergyBlock {
    default boolean canConnectCable(BlockState state, Direction direction) { return true; }
}