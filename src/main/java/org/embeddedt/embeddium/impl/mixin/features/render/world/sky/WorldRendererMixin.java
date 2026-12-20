package org.embeddedt.embeddium.impl.mixin.features.render.world.sky;

import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.level.material.FogType;
import org.embeddedt.embeddium.impl.render.ShaderModBridge;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public class WorldRendererMixin {
    @Shadow
    @Final
    private GameRenderer gameRenderer;

    /**
     * Prevents the sky layer from rendering when submerged underwater while still allowing
     * LevelRenderer.addSkyPass to clear the sky render target to fogColor in the 26.4.1 FrameGraph.
     */
    @Inject(method = "shouldRenderSky", at = @At("HEAD"), cancellable = true)
    private void preShouldRenderSky(CallbackInfoReturnable<Boolean> cir) {
        if (ShaderModBridge.areShadersEnabled()) {
            return;
        }

        if (this.gameRenderer.mainCamera().getFogType() == FogType.WATER) {
            cir.setReturnValue(false);
        }
    }
}
