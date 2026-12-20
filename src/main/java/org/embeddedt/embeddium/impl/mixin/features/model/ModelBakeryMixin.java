package org.embeddedt.embeddium.impl.mixin.features.model;

import net.minecraft.client.resources.model.ModelDiscovery;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.cuboid.CuboidModel;
import net.minecraft.client.resources.model.cuboid.CuboidModelElement;
import net.minecraft.client.resources.model.cuboid.UnbakedCuboidGeometry;
import net.minecraft.resources.Identifier;
import org.embeddedt.embeddium.impl.model.EpsilonizableBlockElement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ModelDiscovery.class)
public class ModelBakeryMixin {
    @Inject(method = "createAndQueueWrapper", at = @At("HEAD"))
    private void epsilonizeBlockModel(Identifier pLocation, UnbakedModel model, CallbackInfoReturnable<?> cir) {
        if(pLocation.getPath().startsWith("block/")) {
            if(model instanceof CuboidModel cm && cm.geometry() instanceof UnbakedCuboidGeometry ucg) {
                try {
                    for(CuboidModelElement vanillaElement : ucg.elements()) {
                        ((EpsilonizableBlockElement)(Object)vanillaElement).embeddium$epsilonize();
                    }
                } catch(Throwable ignored) {
                    // Epsilonizing isn't critical, make sure it doesn't prevent resource reload
                }
            }
        }
    }
}
