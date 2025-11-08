package io.github.asakura2811.galaxypower.item;

import io.github.asakura2811.galaxypower.GalaxyPower;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

import static io.github.asakura2811.galaxypower.tag.ModBlockTags.Blocks.NEEDS_GALAXY_TOOL;

public class ModToolTiers {
    public static final Tier GALAXY = TierSortingRegistry.registerTier(new ForgeTier(5, 2500, 10.0F, 5.0F, 15,
            NEEDS_GALAXY_TOOL, () -> Ingredient.of(ModItems.GALAXY_SHARD.get())), new ResourceLocation(GalaxyPower.MOD_ID, "galaxy"), List.of(Tiers.NETHERITE), List.of());
}
