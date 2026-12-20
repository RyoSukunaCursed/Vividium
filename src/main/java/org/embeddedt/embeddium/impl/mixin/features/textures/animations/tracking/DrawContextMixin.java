package org.embeddedt.embeddium.impl.mixin.features.textures.animations.tracking;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.embeddedt.embeddium.api.render.texture.SpriteUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public class DrawContextMixin {
    @Inject(method = "blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;IIIIIIIII)V", at = @At("HEAD"))
    private void preDrawSprite(GuiPipeline pipeline, TextureAtlasSprite sprite, int i, int j, int k, int l, int m, int n, int o, int p, int q, CallbackInfo ci)
    {
        SpriteUtil.markSpriteActive(sprite);
    }

    @Inject(method = "blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;IIIII)V", at = @At("HEAD"))
    private void preDrawSprite(GuiPipeline pipeline, TextureAtlasSprite sprite, int i, int j, int k, int l, int m, CallbackInfo ci)
    {
        SpriteUtil.markSpriteActive(sprite);
    }
}
