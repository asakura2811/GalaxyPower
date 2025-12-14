package io.github.asakura2811.galaxypower;

import com.mojang.logging.LogUtils;
import io.github.asakura2811.galaxypower.block.ModBlocks;
import io.github.asakura2811.galaxypower.block.entity.ModBlockEntities;
import io.github.asakura2811.galaxypower.block.entity.renderer.StarPowerInfuserBlockEntityRenderer;
import io.github.asakura2811.galaxypower.item.ModItemGroups;
import io.github.asakura2811.galaxypower.item.ModItems;
import io.github.asakura2811.galaxypower.recipe.ModRecipes;
import io.github.asakura2811.galaxypower.screen.ModMenuTypes;
import net.minecraft.client.renderer.RenderType;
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
        ModItemGroups.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.GALAXY_SHARD);
        }

        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.STAR_PICKAXE);
            event.accept(ModItems.STAR_AXE);
            event.accept(ModItems.STAR_SHOVEL);
            event.accept(ModItems.STAR_HOE);

            event.accept(ModItems.GALAXY_PICKAXE);
            event.accept(ModItems.GALAXY_AXE);
            event.accept(ModItems.GALAXY_SHOVEL);
            event.accept(ModItems.GALAXY_HOE);
        }

        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.STAR_SWORD);
            event.accept(ModItems.GALAXY_SWORD);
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
            event.registerBlockEntityRenderer(ModBlockEntities.STAR_POWER_INFUSER_BLOCK_ENTITY.get(), StarPowerInfuserBlockEntityRenderer::new);
        }

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                setRenderLayer(ModBlocks.GALAXY_CLUSTER.get(), RenderType.cutout());
                setRenderLayer(ModBlocks.LARGE_GALAXY_BUD.get(), RenderType.cutout());
                setRenderLayer(ModBlocks.MEDIUM_GALAXY_BUD.get(), RenderType.cutout());
                setRenderLayer(ModBlocks.SMALL_GALAXY_BUD.get(), RenderType.cutout());
                setRenderLayer(ModBlocks.STAR_CLUSTER.get(), RenderType.cutout());
                setRenderLayer(ModBlocks.LARGE_STAR_BUD.get(), RenderType.cutout());
                setRenderLayer(ModBlocks.MEDIUM_STAR_BUD.get(), RenderType.cutout());
                setRenderLayer(ModBlocks.SMALL_STAR_BUD.get(), RenderType.cutout());
            });
        }
    }
}
