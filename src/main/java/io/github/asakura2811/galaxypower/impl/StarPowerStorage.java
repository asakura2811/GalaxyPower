package io.github.asakura2811.galaxypower.impl;

import io.github.asakura2811.galaxypower.api.IStarPower;
import net.minecraft.nbt.CompoundTag;

public class StarPowerStorage implements IStarPower {
    protected long starPower;
    protected long capacity;
    protected long maxReceive;
    protected long maxExtract;

    public StarPowerStorage(long capacity, long maxReceive, long maxExtract) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putLong("StarPower", starPower);
        return tag;
    }

    public void deserializeNBT(CompoundTag tag) {
        starPower = tag.getLong("StarPower");
    }


    @Override
    public long receiveStarPower(long amount, boolean simulate) {
        if (!canReceive()) return 0;

        long received = Math.min(capacity - starPower,
                Math.min(maxReceive, amount));

        if (!simulate) {
            starPower += received;
            onChanged();
        }
        return received;
    }

    @Override
    public long extractStarPower(long amount, boolean simulate) {
        if (!canExtract()) return 0;

        long extracted = Math.min(starPower,
                Math.min(maxExtract, amount));

        if (!simulate) {
            starPower -= extracted;
            onChanged();
        }
        return extracted;
    }

    protected void onChanged() {

    }

    @Override
    public long getStarPowerStored() {
        return starPower;
    }

    @Override
    public long getMaxStarPowerStored() {
        return capacity;
    }

    @Override
    public boolean canReceive() {
        return maxReceive > 0;
    }

    @Override
    public boolean canExtract() {
        return maxExtract > 0;
    }
}
