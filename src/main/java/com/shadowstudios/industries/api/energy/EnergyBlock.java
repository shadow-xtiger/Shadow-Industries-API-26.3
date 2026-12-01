package com.shadowstudios.industries.api.energy;

import net.minecraft.core.Direction;

public interface EnergyBlock {
    default boolean canConnectCable(Direction direction) { return true; }
}