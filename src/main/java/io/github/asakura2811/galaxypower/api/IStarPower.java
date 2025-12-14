package io.github.asakura2811.galaxypower.api;

public interface IStarPower {
    long receiveStarPower(long amount, boolean simulate);

    long extractStarPower(long amount, boolean simulate);

    long getStarPowerStored();

    long getMaxStarPowerStored();

    default boolean canReceive() {
        return true;
    }

    default boolean canExtract() {
        return true;
    }
}
