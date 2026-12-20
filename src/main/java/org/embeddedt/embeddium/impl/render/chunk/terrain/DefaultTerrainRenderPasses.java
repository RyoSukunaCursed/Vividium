package org.embeddedt.embeddium.impl.render.chunk.terrain;

import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import org.jetbrains.annotations.ApiStatus;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DefaultTerrainRenderPasses {
    public static final TerrainRenderPass SOLID = new TerrainRenderPass(ChunkSectionLayer.SOLID, false, false);
    public static final TerrainRenderPass CUTOUT = new TerrainRenderPass(ChunkSectionLayer.CUTOUT, false, true);
    public static final TerrainRenderPass TRANSLUCENT = new TerrainRenderPass(ChunkSectionLayer.TRANSLUCENT, true, false);

    @Deprecated
    public static final TerrainRenderPass[] ALL = new TerrainRenderPass[] { SOLID, CUTOUT, TRANSLUCENT };

    @ApiStatus.Experimental
    public static final Map<ChunkSectionLayer, List<TerrainRenderPass>> RENDER_PASS_MAPPINGS = Map.of(
            ChunkSectionLayer.SOLID, List.of(SOLID),
            ChunkSectionLayer.CUTOUT, List.of(CUTOUT),
            ChunkSectionLayer.TRANSLUCENT, List.of(TRANSLUCENT)
    );

    static {
        if(!RENDER_PASS_MAPPINGS.values().stream().flatMap(Collection::stream).collect(Collectors.toSet()).containsAll(Arrays.asList(ALL))) {
            throw new IllegalStateException("Render pass mappings are not complete");
        }
    }
}
