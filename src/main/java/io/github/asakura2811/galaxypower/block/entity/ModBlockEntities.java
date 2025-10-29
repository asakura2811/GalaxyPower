package io.github.asakura2811.galaxypower.block.entity;

import io.github.asakura2811.galaxypower.GalaxyPower;
import io.github.asakura2811.galaxypower.block.ModBlocks;
import io.github.asakura2811.galaxypower.block.entity.custom.GalaxyPowerInfuserBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, GalaxyPower.MOD_ID);

    public static final RegistryObject<BlockEntityType<GalaxyPowerInfuserBlockEntity>> GALAXY_POWER_INFUSER_BLOCK_ENTITY = BLOCK_ENTITIES.register("galaxy_power_infuser_block_entity", () -> BlockEntityType.Builder.of(GalaxyPowerInfuserBlockEntity::new, ModBlocks.GALAXY_POWER_INFUSER.get()).build(null));

    public static void  register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
