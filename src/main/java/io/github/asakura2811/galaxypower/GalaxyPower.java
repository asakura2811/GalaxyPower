package io.github.asakura2811.galaxypower;

import com.mojang.logging.LogUtils;
import io.github.asakura2811.galaxypower.block.ModBlocks;
import io.github.asakura2811.galaxypower.block.entity.ModBlockEntities;
import io.github.asakura2811.galaxypower.block.entity.renderer.GalaxyPowerInfuserBlockEntityRenderer;
import io.github.asakura2811.galaxypower.item.ModItems;
import io.github.asakura2811.galaxypower.recipe.ModRecipes;
import io.github.asakura2811.galaxypower.screen.ModMenuTypes;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

import static net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer;

@Mod(GalaxyPower.MOD_ID)
public class GalaxyPower {
    public static final String MOD_ID = "galaxypower";
    private static final Logger LOGGER = LogUtils.getLogger();

    public GalaxyPower() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModRecipes.register(modEventBus);

        CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.GALAXY_SHARD);
        }

        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.GALAXY_BLOCK);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(ModBlockEntities.GALAXY_POWER_INFUSER_BLOCK_ENTITY.get(), GalaxyPowerInfuserBlockEntityRenderer::new);
        }

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                setRenderLayer(ModBlocks.GALAXY_CLUSTER.get(), net.minecraft.client.renderer.RenderType.cutout());
                setRenderLayer(ModBlocks.LARGE_GALAXY_BUD.get(), net.minecraft.client.renderer.RenderType.cutout());
                setRenderLayer(ModBlocks.MEDIUM_GALAXY_BUD.get(), net.minecraft.client.renderer.RenderType.cutout());
                setRenderLayer(ModBlocks.SMALL_GALAXY_BUD.get(), net.minecraft.client.renderer.RenderType.cutout());
            });
        }
    }

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GalaxyPower.MOD_ID);

    public static final RegistryObject<CreativeModeTab> GALAXY_POWER_TAB = CREATIVE_MODE_TABS.register("galaxy_power_tab", () -> CreativeModeTab.builder()
            .icon(() -> ModItems.GALAXY_SHARD.get().getDefaultInstance())
            .withSearchBar()
            .title(Component.translatable("itemGroup.galaxypower.galaxy_power_tab"))
            .displayItems((pParameters, pOutput) -> {
                pOutput.accept(ModBlocks.GALAXY_POWER_INFUSER.get());

                pOutput.accept(ModBlocks.GALAXY_BLOCK.get());
                pOutput.accept(ModBlocks.BUDDING_GALAXY.get());
                pOutput.accept(ModBlocks.GALAXY_CLUSTER.get());
                pOutput.accept(ModBlocks.LARGE_GALAXY_BUD.get());
                pOutput.accept(ModBlocks.MEDIUM_GALAXY_BUD.get());
                pOutput.accept(ModBlocks.SMALL_GALAXY_BUD.get());

                pOutput.accept(ModBlocks.GALAXY_POWER_INFUSER.get());
            }).build());
}
