package org.embeddedt.embeddium.impl.mixin.core.render.world;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.extract.LevelExtractor;
import org.embeddedt.embeddium.impl.gl.device.RenderDevice;
import org.embeddedt.embeddium.impl.world.WorldRendererExtended;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelExtractor.class)
public class LevelExtractorMixin {
    @Shadow
    @Final
    private LevelRenderer levelRenderer;

    @Shadow
    private @Nullable ClientLevel level;

    @Inject(method = "setLevel", at = @At("RETURN"))
    private void onSetLevel(@Nullable ClientLevel level, CallbackInfo ci) {
        var renderer = ((WorldRendererExtended) this.levelRenderer).sodium$getWorldRenderer();
        if (renderer == null) {
            return;
        }

        RenderDevice.enterManagedCode();

        try {
            renderer.setWorld(level);
        } finally {
            RenderDevice.exitManagedCode();
        }
    }

    @Inject(method = "allChanged", at = @At("RETURN"))
    private void onAllChanged(CallbackInfo ci) {
        if (this.level == null) {
            return;
        }

        var renderer = ((WorldRendererExtended) this.levelRenderer).sodium$getWorldRenderer();
        if (renderer == null) {
            return;
        }

        RenderDevice.enterManagedCode();

        try {
            renderer.reload();
        } finally {
            RenderDevice.exitManagedCode();
        }
    }
}
