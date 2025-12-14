package io.github.asakura2811.galaxypower.item;

import io.github.asakura2811.galaxypower.GalaxyPower;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, GalaxyPower.MOD_ID);

    public static final RegistryObject<Item> GALAXY_SHARD = ITEMS.register("galaxy_shard", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STAR_SHARD = ITEMS.register("star_shard", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_PICKAXE = ITEMS.register("galaxy_pickaxe", () -> new PickaxeItem(ModToolTiers.GALAXY, 1, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_AXE = ITEMS.register("galaxy_axe", () -> new AxeItem(ModToolTiers.GALAXY, 6, -3, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_SHOVEL = ITEMS.register("galaxy_shovel", () -> new ShovelItem(ModToolTiers.GALAXY, 1.5F, 1, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_HOE = ITEMS.register("galaxy_hoe", () -> new HoeItem(ModToolTiers.GALAXY, -4, 0, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_SWORD = ITEMS.register("galaxy_sword", () -> new SwordItem(ModToolTiers.GALAXY, 4, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_HELMET = ITEMS.register("galaxy_helmet", () -> new ArmorItem(ModArmorMaterials.GALAXY, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_CHESTPLATE = ITEMS.register("galaxy_chestplate", () -> new ArmorItem(ModArmorMaterials.GALAXY, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_LEGGINGS = ITEMS.register("galaxy_leggings", () -> new ArmorItem(ModArmorMaterials.GALAXY, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> GALAXY_BOOTS = ITEMS.register("galaxy_boots", () -> new ArmorItem(ModArmorMaterials.GALAXY, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> STAR_PICKAXE = ITEMS.register("star_pickaxe", () -> new PickaxeItem(ModToolTiers.STAR, 1, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> STAR_AXE = ITEMS.register("star_axe", () -> new AxeItem(ModToolTiers.STAR, 5, -3f, new Item.Properties()));
    public static final RegistryObject<Item> STAR_SHOVEL = ITEMS.register("star_shovel", () -> new ShovelItem(ModToolTiers.STAR, 1.5F, 1, new Item.Properties()));
    public static final RegistryObject<Item> STAR_HOE = ITEMS.register("star_hoe", () -> new HoeItem(ModToolTiers.STAR, -5, 0, new Item.Properties()));
    public static final RegistryObject<Item> STAR_SWORD = ITEMS.register("star_sword", () -> new SwordItem(ModToolTiers.STAR, 3, -2.6F, new Item.Properties()));
    public static final RegistryObject<Item> STAR_HELMET = ITEMS.register("star_helmet", () -> new ArmorItem(ModArmorMaterials.STAR, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> STAR_CHESTPLATE = ITEMS.register("star_chestplate", () -> new ArmorItem(ModArmorMaterials.STAR, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> STAR_LEGGINGS = ITEMS.register("star_leggings", () -> new ArmorItem(ModArmorMaterials.STAR, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> STAR_BOOTS = ITEMS.register("star_boots", () -> new ArmorItem(ModArmorMaterials.STAR, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
