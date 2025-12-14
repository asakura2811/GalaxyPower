package io.github.asakura2811.galaxypower.compat.jade;

import io.github.asakura2811.galaxypower.GalaxyPower;
import io.github.asakura2811.galaxypower.api.IStarPower;
import io.github.asakura2811.galaxypower.block.entity.custom.StarPowerStorageUnitBlockEntity;
import io.github.asakura2811.galaxypower.capability.StarPowerCapability;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum StarPowerStorageUnitComponentProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag data = accessor.getServerData();

        tooltip.add(Component.translatable("tooltip.galaxypower.generate_rate", data.getInt("GenerateRate")));
        tooltip.add(Component.translatable("tooltip.galaxypower.star_power", data.getLong("StarPower"), data.getLong("MaxStarPower")));
    }



    @Override
    public void appendServerData(CompoundTag tag, BlockAccessor accessor) {
        if (!(accessor.getBlockEntity() instanceof StarPowerStorageUnitBlockEntity blockEntity)) {
            return;
        }

        var capability = blockEntity.getCapability(StarPowerCapability.STAR_POWER);

        if (capability.isPresent()) {
            IStarPower starPower = capability.orElseThrow(IllegalStateException::new);
            tag.putInt("GenerateRate", StarPowerStorageUnitBlockEntity.generateRate);
            tag.putLong("StarPower", starPower.getStarPowerStored());
            tag.putLong("MaxStarPower", starPower.getMaxStarPowerStored());
        }
    }



    @Override
    public ResourceLocation getUid() {
        return new ResourceLocation(GalaxyPower.MOD_ID, "star_power_storage_unit");
    }
}
