package org.embeddedt.embeddium.impl.render.fluid;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;

public class EmbeddiumFluidSpriteCache {
    private final TextureAtlasSprite[] sprites = new TextureAtlasSprite[3];

    public TextureAtlasSprite[] getSprites(BlockAndTintGetter world, BlockPos pos, FluidState fluidState) {
        Minecraft mc = Minecraft.getInstance();
        FluidModel defaultModel = mc.getModelManager().getFluidStateModelSet().get(fluidState);
        FluidModel model = IClientFluidTypeExtensions.of(fluidState).getModel(fluidState, world, pos, defaultModel);
        sprites[0] = model.stillMaterial().sprite();
        sprites[1] = model.flowingMaterial().sprite();
        sprites[2] = model.overlayMaterial() != null ? model.overlayMaterial().sprite() : null;
        return sprites;
    }
}
