package org.embeddedt.embeddium.impl.mixin.core.model.quad;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.cuboid.CuboidFace;
import net.minecraft.client.resources.model.cuboid.FaceBakery;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import org.embeddedt.embeddium.impl.model.quad.BakedQuadView;
import org.embeddedt.embeddium.impl.model.quad.properties.ModelQuadFlags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FaceBakery.class)
public class BakedQuadFactoryMixin {
    /**
     * @author embeddedt
     * @reason Check if quad's UVs are contained within the sprite's boundaries; if so, mark it as having a trusted sprite
     * (meaning the particle sprite matches the encoded UVs)
     */
    @ModifyReturnValue(
            method = "bakeQuad(Lnet/minecraft/client/resources/model/ModelBaker$Interner;Lorg/joml/Vector3fc;Lorg/joml/Vector3fc;Lnet/minecraft/client/resources/model/cuboid/CuboidFace$UVs;Lcom/mojang/math/Quadrant;Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;Lnet/minecraft/core/Direction;Lnet/minecraft/client/renderer/block/dispatch/ModelState;Lnet/minecraft/client/resources/model/cuboid/CuboidRotation;)Lnet/minecraft/client/resources/model/geometry/BakedQuad;",
            at = @At("RETURN")
    )
    private static BakedQuad setMaterialClassification(
            BakedQuad quad,
            @Local(ordinal = 0, argsOnly = true) CuboidFace.UVs uvs,
            @Local(ordinal = 0, argsOnly = true) BakedQuad.MaterialInfo materialInfo
    ) {
        TextureAtlasSprite sprite = materialInfo.sprite();
        if (sprite.getClass() == TextureAtlasSprite.class && sprite.contents().getClass() == SpriteContents.class) {
            float minUV = Math.min(Math.min(uvs.minU(), uvs.maxU()), Math.min(uvs.minV(), uvs.maxV()));
            float maxUV = Math.max(Math.max(uvs.minU(), uvs.maxU()), Math.max(uvs.minV(), uvs.maxV()));

            if (minUV >= 0 && maxUV <= 16) {
                var view = (BakedQuadView) (Object) quad;
                view.addFlags(ModelQuadFlags.IS_TRUSTED_SPRITE);
            }
        }
        return quad;
    }
}
