package org.embeddedt.embeddium.impl.render.chunk;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public record ChunkRenderMatrices(Matrix4fc projection, Matrix4fc modelView) {
    public static ChunkRenderMatrices from(Matrix4f pose) {
        return new ChunkRenderMatrices(new Matrix4f(), new Matrix4f(pose));
    }

    public static ChunkRenderMatrices from(Matrix4fc projection, Matrix4fc pose) {
        return new ChunkRenderMatrices(new Matrix4f(projection), new Matrix4f(pose));
    }
}
