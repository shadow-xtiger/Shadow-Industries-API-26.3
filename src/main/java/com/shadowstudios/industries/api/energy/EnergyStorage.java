package com.shadowstudios.industries.api.energy;

public class EnergyStorage {

    private int energy;
    private final int maxEnergy;

    public EnergyStorage(int maxEnergy) {
        this(maxEnergy, 0);
    }

    public EnergyStorage(int maxEnergy, int energy) {
        if (maxEnergy < 0) {
            throw new IllegalArgumentException("Max energy cannot be negative");
        }

        this.maxEnergy = maxEnergy;
        this.energy = Math.clamp(energy, 0, maxEnergy);
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getAvailableSpace() {
        return maxEnergy - energy;
    }

    public int addEnergy(int amount) {
        validateAmount(amount);

        int accepted = Math.min(amount, getAvailableSpace());
        energy += accepted;

        return amount - accepted;
    }

    public int removeEnergy(int amount) {
        validateAmount(amount);

        int extracted = Math.min(amount, energy);
        energy -= extracted;

        return amount - extracted;
    }

    public void setEnergy(int energy) {
        this.energy = Math.clamp(energy, 0, maxEnergy);
    }

    private static void validateAmount(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Energy amount cannot be negative");
        }
    }
}