package io.github.asakura2811.galaxypower.item;

import io.github.asakura2811.galaxypower.GalaxyPower;
import io.github.asakura2811.galaxypower.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModItemGroups {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GalaxyPower.MOD_ID);

    public static final RegistryObject<CreativeModeTab> GALAXY_POWER_TAB = CREATIVE_MODE_TABS.register("galaxy_power_tab", () -> CreativeModeTab.builder()
            .icon(() -> ModItems.GALAXY_SHARD.get().getDefaultInstance())
            .withSearchBar()
            .title(Component.translatable("itemGroup.galaxypower.galaxy_power_tab"))
            .displayItems((pParameters, pOutput) -> {
                pOutput.accept(ModItems.STAR_SHARD.get());
                pOutput.accept(ModItems.GALAXY_SHARD.get());

                pOutput.accept(ModItems.STAR_HELMET.get());
                pOutput.accept(ModItems.STAR_CHESTPLATE.get());
                pOutput.accept(ModItems.STAR_LEGGINGS.get());
                pOutput.accept(ModItems.STAR_BOOTS.get());

                pOutput.accept(ModItems.STAR_SWORD.get());
                pOutput.accept(ModItems.STAR_PICKAXE.get());
                pOutput.accept(ModItems.STAR_AXE.get());
                pOutput.accept(ModItems.STAR_SHOVEL.get());
                pOutput.accept(ModItems.STAR_HOE.get());

                pOutput.accept(ModItems.GALAXY_HELMET.get());
                pOutput.accept(ModItems.GALAXY_CHESTPLATE.get());
                pOutput.accept(ModItems.GALAXY_LEGGINGS.get());
                pOutput.accept(ModItems.GALAXY_BOOTS.get());

                pOutput.accept(ModItems.GALAXY_SWORD.get());
                pOutput.accept(ModItems.GALAXY_PICKAXE.get());
                pOutput.accept(ModItems.GALAXY_AXE.get());
                pOutput.accept(ModItems.GALAXY_SHOVEL.get());
                pOutput.accept(ModItems.GALAXY_HOE.get());

                pOutput.accept(ModBlocks.STAR_BLOCK.get());
                pOutput.accept(ModBlocks.BUDDING_STAR.get());
                pOutput.accept(ModBlocks.STAR_CLUSTER.get());
                pOutput.accept(ModBlocks.LARGE_STAR_BUD.get());
                pOutput.accept(ModBlocks.MEDIUM_STAR_BUD.get());
                pOutput.accept(ModBlocks.SMALL_STAR_BUD.get());

                pOutput.accept(ModBlocks.GALAXY_BLOCK.get());
                pOutput.accept(ModBlocks.BUDDING_GALAXY.get());
                pOutput.accept(ModBlocks.GALAXY_CLUSTER.get());
                pOutput.accept(ModBlocks.LARGE_GALAXY_BUD.get());
                pOutput.accept(ModBlocks.MEDIUM_GALAXY_BUD.get());
                pOutput.accept(ModBlocks.SMALL_GALAXY_BUD.get());

                pOutput.accept(ModBlocks.STAR_POWER_INFUSER.get());
            }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
