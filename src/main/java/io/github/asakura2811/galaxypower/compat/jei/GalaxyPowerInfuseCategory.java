package io.github.asakura2811.galaxypower.compat.jei;

import io.github.asakura2811.galaxypower.GalaxyPower;
import io.github.asakura2811.galaxypower.block.ModBlocks;
import io.github.asakura2811.galaxypower.recipe.custom.GalaxyPowerInfuseRecipe;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class GalaxyPowerInfuseCategory implements IRecipeCategory<GalaxyPowerInfuseRecipe> {
    public static final ResourceLocation UID = new ResourceLocation(GalaxyPower.MOD_ID, "galaxy_power_infuse");
    public static final ResourceLocation TEXTURE = new ResourceLocation(GalaxyPower.MOD_ID, "textures/gui/no_gui.png");

    public static final RecipeType<GalaxyPowerInfuseRecipe> GALAXY_POWER_INFUSE_RECIPE_TYPE = new RecipeType<>(UID, GalaxyPowerInfuseRecipe.class);

    public final IDrawable background;
    public final IDrawable icon;

    public GalaxyPowerInfuseCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(TEXTURE, 0, 0, 85, 31);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.GALAXY_POWER_INFUSER.get()));
    }

    @Override
    public RecipeType<GalaxyPowerInfuseRecipe> getRecipeType() {
        return GALAXY_POWER_INFUSE_RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("recipe.galaxypower.galaxy_power_infuse");
    }

    @Override
    public @Nullable IDrawable getBackground() {
        return this.background;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, GalaxyPowerInfuseRecipe recipe, IFocusGroup iFocusGroup) {
        builder.addSlot(RecipeIngredientRole.INPUT, 8, 8).addIngredients(recipe.getIngredients().get(0));
        builder.addSlot(RecipeIngredientRole.OUTPUT, 62, 8).addItemStack(recipe.getResultItem(null));
    }
}
