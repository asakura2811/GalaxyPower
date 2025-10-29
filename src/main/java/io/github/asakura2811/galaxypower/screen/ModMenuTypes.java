package io.github.asakura2811.galaxypower.screen;

import io.github.asakura2811.galaxypower.GalaxyPower;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.network.IContainerFactory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, GalaxyPower.MOD_ID);

//    public static final RegistryObject<MenuType<GalaxyPowerInfuseCraftingTableMenu>> GALAXY_POWER_INFUSE_CRAFTING_TABLE_MENU =
//            registerMenuType("galaxy_power_infuse_crafting_table_menu", GalaxyPowerInfuseCraftingTableMenu::new);


    private static <T extends AbstractContainerMenu> RegistryObject<MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IForgeMenuType.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}