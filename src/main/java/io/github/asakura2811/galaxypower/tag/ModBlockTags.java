package io.github.asakura2811.galaxypower.tag;

import io.github.asakura2811.galaxypower.GalaxyPower;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
    public static class Blocks {
        public static final TagKey<Block> NEEDS_STAR_TOOL = TagKey.create(Registries.BLOCK, new ResourceLocation(GalaxyPower.MOD_ID, "needs_star_tool"));
        public static final TagKey<Block> NEEDS_GALAXY_TOOL = TagKey.create(Registries.BLOCK, new ResourceLocation(GalaxyPower.MOD_ID, "needs_galaxy_tool"));

        private static TagKey<Block> tag(String name) {
            return BlockTags.create(new ResourceLocation(GalaxyPower.MOD_ID, name));
        }
    }
}
