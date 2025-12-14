package io.github.asakura2811.galaxypower.block;

import io.github.asakura2811.galaxypower.GalaxyPower;
import io.github.asakura2811.galaxypower.block.custom.BuddingGalaxyBlock;
import io.github.asakura2811.galaxypower.block.custom.BuddingStarBlock;
import io.github.asakura2811.galaxypower.block.custom.StarPowerInfuserBlock;
import io.github.asakura2811.galaxypower.block.custom.StarPowerStorageUnitBlock;
import io.github.asakura2811.galaxypower.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, GalaxyPower.MOD_ID);

    public static final RegistryObject<Block> GALAXY_BLOCK = registerBlock("galaxy_block", () -> new Block(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).mapColor(MapColor.COLOR_BLUE)));
    public static final RegistryObject<Block> STAR_BLOCK = registerBlock("star_block", () -> new Block(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> BUDDING_GALAXY = registerBlock("budding_galaxy", () -> new BuddingGalaxyBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).randomTicks().pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> BUDDING_STAR = registerBlock("budding_star", () -> new BuddingStarBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).randomTicks().pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> STAR_POWER_INFUSER = registerBlock("star_power_infuser", () -> new StarPowerInfuserBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final RegistryObject<Block> STAR_POWER_STORAGE_UNIT = registerBlock("star_power_storage_unit", () -> new StarPowerStorageUnitBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final RegistryObject<Block> GALAXY_CLUSTER = registerBlock("galaxy_cluster", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.of().forceSolidOn().noOcclusion().randomTicks().sound(SoundType.AMETHYST_CLUSTER).strength(1.5F).lightLevel((p_152632_) -> 5).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> LARGE_GALAXY_BUD = registerBlock("large_galaxy_bud", () -> new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(GALAXY_CLUSTER.get()).sound(SoundType.MEDIUM_AMETHYST_BUD).forceSolidOn().lightLevel((p_152629_) -> 4).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> MEDIUM_GALAXY_BUD = registerBlock("medium_galaxy_bud", () -> new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(GALAXY_CLUSTER.get()).sound(SoundType.LARGE_AMETHYST_BUD).forceSolidOn().lightLevel((p_152617_) -> 2).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> SMALL_GALAXY_BUD = registerBlock("small_galaxy_bud", () -> new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(GALAXY_CLUSTER.get()).sound(SoundType.SMALL_AMETHYST_BUD).forceSolidOn().lightLevel((p_187409_) -> 1).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> STAR_CLUSTER = registerBlock("star_cluster", () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.of().forceSolidOn().noOcclusion().randomTicks().sound(SoundType.AMETHYST_CLUSTER).strength(1.5F).lightLevel((p_152632_) -> 5).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> LARGE_STAR_BUD = registerBlock("large_star_bud", () -> new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(STAR_CLUSTER.get()).sound(SoundType.MEDIUM_AMETHYST_BUD).forceSolidOn().lightLevel((p_152629_) -> 4).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> MEDIUM_STAR_BUD = registerBlock("medium_star_bud", () -> new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(STAR_CLUSTER.get()).sound(SoundType.LARGE_AMETHYST_BUD).forceSolidOn().lightLevel((p_152617_) -> 2).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> SMALL_STAR_BUD = registerBlock("small_star_bud", () -> new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(STAR_CLUSTER.get()).sound(SoundType.SMALL_AMETHYST_BUD).forceSolidOn().lightLevel((p_187409_) -> 1).pushReaction(PushReaction.DESTROY)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}