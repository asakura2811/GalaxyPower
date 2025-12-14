package io.github.asakura2811.galaxypower.capability;

import io.github.asakura2811.galaxypower.api.IStarPower;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class StarPowerCapability {
    public static Capability<IStarPower> STAR_POWER =
            CapabilityManager.get(new CapabilityToken<>() {});
}
