package org.embeddedt.embeddium.impl.render.chunk;

import org.jetbrains.annotations.Nullable;

import java.util.List;
import net.minecraft.client.renderer.SectionBufferBuilderPack;
import net.minecraft.client.renderer.SectionBufferBuilderPool;

public class NonStoringBuilderPool extends SectionBufferBuilderPool {
    public NonStoringBuilderPool() {
        super(List.of(new SectionBufferBuilderPack()));
    }

    @Nullable
    @Override
    public SectionBufferBuilderPack acquire() {
        return null;
    }

    @Override
    public void release(SectionBufferBuilderPack blockBufferBuilderStorage) {
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public int getFreeBufferCount() {
        return 0;
    }
}
