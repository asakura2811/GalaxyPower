package io.github.asakura2811.galaxypower.block.entity.custom;

import io.github.asakura2811.galaxypower.api.IStarPower;
import io.github.asakura2811.galaxypower.block.entity.ModBlockEntities;
import io.github.asakura2811.galaxypower.capability.StarPowerCapability;
import io.github.asakura2811.galaxypower.impl.StarPowerStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.Nullable;

public class StarPowerStorageUnitBlockEntity extends BlockEntity {
    public static int generateRate = 0;
    protected final ContainerData data;
    private final StarPowerStorage starPower = new StarPowerStorage(64000, 500, 500) {
                @Override
                protected void onChanged() {
                    setChanged();
                }
            };

    private final LazyOptional<IStarPower> starPowerCap = LazyOptional.of(() -> starPower);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        if (cap == StarPowerCapability.STAR_POWER) {
            return starPowerCap.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        starPowerCap.invalidate();
    }

    public StarPowerStorageUnitBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.STAR_POWER_STORAGE_UNIT_BLOCK_ENTITY.get(), pos, state);

        this.data = new ContainerData() {

            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> (int) starPower.getMaxStarPowerStored();
                    case 1 -> (int) starPower.getStarPowerStored();
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> {}
                    case 1 -> {
                        long diff = value - starPower.getStarPowerStored();

                        if (diff > 0) {
                            starPower.receiveStarPower(diff, false);
                        } else if (diff < 0) {
                            starPower.extractStarPower(-diff, false);
                        }
                    }
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);

        tag.put("StarPower", starPower.serializeNBT());
    }


    @Override
    public void load(CompoundTag tag) {
        super.load(tag);

        if (tag.contains("StarPower")) {
            starPower.deserializeNBT(tag.getCompound("StarPower"));
        }
    }



    public static void tick(Level level, BlockPos pos, BlockState state, StarPowerStorageUnitBlockEntity blockEntity) {
        if (level.isClientSide) return;

        if (level.isNight() && level.canSeeSky(pos)) {
            generateRate += 16;

            if (level.isRaining()) {
                generateRate -= 4;
            }

            if (level.isThundering()) {
                generateRate -= 4;
            }
        }
        blockEntity.starPower.receiveStarPower(generateRate, false);
    }


    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }
}
