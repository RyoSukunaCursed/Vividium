package org.embeddedt.embeddium.impl.mixin.core.model;

import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.core.Direction;
import org.embeddedt.embeddium.impl.model.quad.BakedQuadView;
import org.embeddedt.embeddium.impl.model.quad.properties.ModelQuadFlags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(QuadCollection.Builder.class)
public class SimpleBakedModelBuilderMixin {
    @Inject(method = "addCulledFace", at = @At("HEAD"))
    private void setVanillaShadingFlagCulled(Direction direction, BakedQuad quad, CallbackInfoReturnable<QuadCollection.Builder> cir) {
        ((BakedQuadView) (Object) quad).addFlags(ModelQuadFlags.IS_VANILLA_SHADED);
    }

    @Inject(method = "addUnculledFace", at = @At("HEAD"))
    private void setVanillaShadingFlagUnculled(BakedQuad quad, CallbackInfoReturnable<QuadCollection.Builder> cir) {
        ((BakedQuadView) (Object) quad).addFlags(ModelQuadFlags.IS_VANILLA_SHADED);
    }
}
