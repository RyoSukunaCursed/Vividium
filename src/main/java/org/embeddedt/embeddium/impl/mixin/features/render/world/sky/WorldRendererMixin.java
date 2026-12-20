package org.embeddedt.embeddium.impl.mixin.features.render.world.sky;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.material.FogType;
import org.embeddedt.embeddium.impl.render.ShaderModBridge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public class WorldRendererMixin {
    /**
     * Prevents the sky layer from rendering when submerged underwater.
     */
    @Inject(method = "addSkyPass", at = @At("HEAD"), cancellable = true)
    private void preAddSkyPass(FrameGraphBuilder frameGraphBuilder, CameraRenderState cameraRenderState, GpuBufferSlice fogBuffer, CallbackInfo ci) {
        if (ShaderModBridge.areShadersEnabled()) {
            return;
        }

        if (cameraRenderState.fogType == FogType.WATER) {
            ci.cancel();
        }
    }
}
