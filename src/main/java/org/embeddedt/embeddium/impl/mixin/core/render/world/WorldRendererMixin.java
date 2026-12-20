package org.embeddedt.embeddium.impl.mixin.core.render.world;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.SectionOcclusionGraph;
import net.minecraft.core.BlockPos;
import org.embeddedt.embeddium.impl.gl.device.RenderDevice;
import org.embeddedt.embeddium.impl.render.EmbeddiumWorldRenderer;
import org.embeddedt.embeddium.impl.world.WorldRendererExtended;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public abstract class WorldRendererMixin implements WorldRendererExtended {
    @Shadow
    @Final
    private RenderBuffers renderBuffers;

    @Shadow
    @Final
    private SectionOcclusionGraph sectionOcclusionGraph;

    @Unique
    private EmbeddiumWorldRenderer renderer;

    @Override
    public EmbeddiumWorldRenderer sodium$getWorldRenderer() {
        return this.renderer;
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(CallbackInfo ci) {
        this.renderer = new EmbeddiumWorldRenderer(Minecraft.getInstance());
    }

    @Inject(method = "resetLevelRenderData", at = @At("RETURN"))
    private void onResetLevelRenderData(CallbackInfo ci) {
        if (this.renderer != null && Minecraft.getInstance().level == null) {
            RenderDevice.enterManagedCode();

            try {
                this.renderer.setWorld(null);
            } finally {
                RenderDevice.exitManagedCode();
            }
        }
    }

    @Inject(method = "hasRenderedAllSections", at = @At("HEAD"), cancellable = true)
    private void onHasRenderedAllSections(CallbackInfoReturnable<Boolean> cir) {
        // RenderPearl (both Vulkan and OpenGL) manages chunk section compilation in 26.4.1
    }

    @Inject(method = "isSectionCompiledAndVisible", at = @At("HEAD"), cancellable = true)
    private void onIsSectionCompiledAndVisible(BlockPos pos, long expectedSectionFlags, CallbackInfoReturnable<Boolean> cir) {
        // RenderPearl (both Vulkan and OpenGL) manages section visibility in 26.4.1
    }

    @Inject(method = "invalidateCompiledGeometry", at = @At("RETURN"))
    private void onReload(CallbackInfo ci) {
        if (this.renderer != null) {
            RenderDevice.enterManagedCode();

            try {
                this.renderer.reload();
            } finally {
                RenderDevice.exitManagedCode();
            }
        }
    }
}
