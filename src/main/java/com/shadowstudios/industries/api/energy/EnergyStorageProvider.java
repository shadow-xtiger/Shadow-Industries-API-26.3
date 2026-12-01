package com.shadowstudios.industries.api.energy;

import org.jspecify.annotations.NonNull;

public interface EnergyStorageProvider {
    @NonNull EnergyStorage getEnergyStorage();
}
