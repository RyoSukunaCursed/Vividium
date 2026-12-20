package org.embeddedt.embeddium.impl.mixin.core.render.world;

/**
 * In Minecraft 26.1, vanilla's SectionRenderDispatcher requires an active
 * SectionBufferBuilderPool to compile chunk sections, so we do not redirect allocation.
 */
public class BufferBuilderStorageMixin {
}
