package io.github.asakura2811.galaxypower.compat.jade;

import io.github.asakura2811.galaxypower.block.custom.StarPowerStorageUnitBlock;
import io.github.asakura2811.galaxypower.block.entity.custom.StarPowerStorageUnitBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadeGalaxyPowerPlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(StarPowerStorageUnitComponentProvider.INSTANCE, StarPowerStorageUnitBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(StarPowerStorageUnitComponentProvider.INSTANCE, StarPowerStorageUnitBlock.class);
    }
}
