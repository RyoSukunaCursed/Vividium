package org.embeddedt.embeddium.impl.chunk;

import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
import org.embeddedt.embeddium.impl.render.chunk.compile.ChunkBuildBuffers;
import org.embeddedt.embeddium.impl.render.chunk.terrain.material.DefaultMaterials;
import org.embeddedt.embeddium.impl.render.chunk.terrain.material.Material;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.SectionPos;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import org.embeddedt.embeddium.api.MeshAppender;

import java.util.List;

public class MeshAppenderRenderer {
    private static ChunkSectionLayer toChunkSectionLayer(RenderType type) {
        if (type == RenderTypes.translucentMovingBlock()) {
            return ChunkSectionLayer.TRANSLUCENT;
        } else if (type == RenderTypes.cutoutMovingBlock()) {
            return ChunkSectionLayer.CUTOUT;
        } else {
            return ChunkSectionLayer.SOLID;
        }
    }

    public static void renderMeshAppenders(List<MeshAppender> appenders, BlockAndTintGetter world, SectionPos origin, ChunkBuildBuffers buffers) {
        if (appenders.isEmpty()) {
            return;
        }

        ReferenceArraySet<Material> usedMaterials = new ReferenceArraySet<>();

        MeshAppender.Context context = new MeshAppender.Context(type -> {
            var material = DefaultMaterials.forRenderLayer(toChunkSectionLayer(type));
            usedMaterials.add(material);
            return buffers.get(material).asVertexConsumer(material);
        }, world, origin);

        for (MeshAppender appender : appenders) {
            appender.render(context);
        }

        if (usedMaterials.isEmpty()) {
            return;
        }

        for(Material material : usedMaterials) {
            buffers.get(material).asVertexConsumer(material).close();
        }
    }
}
