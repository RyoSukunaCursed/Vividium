package org.embeddedt.embeddium.impl.mixin.core.render.world;

import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.SectionBufferBuilderPool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * In Minecraft 26.4.1 (RenderPearl Vulkan & OpenGL), vanilla's SectionRenderDispatcher
 * requires an active SectionBufferBuilderPool to compile chunk sections.
 */
@Mixin(RenderBuffers.class)
public class BufferBuilderStorageMixin {
    @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SectionBufferBuilderPool;allocate(I)Lnet/minecraft/client/renderer/SectionBufferBuilderPool;"))
    private SectionBufferBuilderPool sodium$doNotAllocateChunks(int i) {
        return SectionBufferBuilderPool.allocate(i);
    }
}
