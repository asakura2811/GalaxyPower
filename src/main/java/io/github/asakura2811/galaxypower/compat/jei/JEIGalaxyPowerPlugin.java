package io.github.asakura2811.galaxypower.compat.jei;

import io.github.asakura2811.galaxypower.GalaxyPower;
import io.github.asakura2811.galaxypower.block.ModBlocks;
import io.github.asakura2811.galaxypower.recipe.custom.GalaxyPowerInfuseRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;

@JeiPlugin
public class JEIGalaxyPowerPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(GalaxyPower.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new GalaxyPowerInfuseCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();

        List<GalaxyPowerInfuseRecipe> galaxyPowerInfuseRecipes = recipeManager.getAllRecipesFor(GalaxyPowerInfuseRecipe.Type.INSTANCE);
        registration.addRecipes(GalaxyPowerInfuseCategory.GALAXY_POWER_INFUSE_RECIPE_TYPE, galaxyPowerInfuseRecipes);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        IModPlugin.super.registerGuiHandlers(registration);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.GALAXY_POWER_INFUSER.get().asItem()), GalaxyPowerInfuseCategory.GALAXY_POWER_INFUSE_RECIPE_TYPE);
    }
}
