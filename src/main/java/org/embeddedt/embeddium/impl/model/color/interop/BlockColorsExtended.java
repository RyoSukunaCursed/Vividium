package org.embeddedt.embeddium.impl.model.color.interop;

import it.unimi.dsi.fastutil.objects.Reference2ReferenceMap;
import it.unimi.dsi.fastutil.objects.ReferenceSet;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.world.level.block.Block;

import java.util.List;

public interface BlockColorsExtended {
    static Reference2ReferenceMap<Block, List<BlockTintSource>> getProviders(BlockColors blockColors) {
        return ((BlockColorsExtended) blockColors).sodium$getProviders();
    }

    static ReferenceSet<Block> getOverridenVanillaBlocks(BlockColors blockColors) {
        return ((BlockColorsExtended) blockColors).sodium$getOverridenVanillaBlocks();
    }

    Reference2ReferenceMap<Block, List<BlockTintSource>> sodium$getProviders();

    ReferenceSet<Block> sodium$getOverridenVanillaBlocks();
}
