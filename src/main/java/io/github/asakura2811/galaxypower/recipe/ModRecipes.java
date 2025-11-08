package io.github.asakura2811.galaxypower.recipe;

import io.github.asakura2811.galaxypower.GalaxyPower;
import io.github.asakura2811.galaxypower.recipe.custom.GalaxyPowerInfuseRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, GalaxyPower.MOD_ID);

    public static final RegistryObject<RecipeSerializer<GalaxyPowerInfuseRecipe>> GALAXY_POWER_INFUSER_SERIALIZER = SERIALIZERS.register("galaxy_power_infuse", () -> GalaxyPowerInfuseRecipe.Serializer.INSTANCE);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}