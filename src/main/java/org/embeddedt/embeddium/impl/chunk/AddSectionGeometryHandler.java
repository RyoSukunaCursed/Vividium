package org.embeddedt.embeddium.impl.chunk;

import org.embeddedt.embeddium.api.ChunkMeshEvent;

/**
 * Forge 26.4.1 does not expose NeoForge's AddSectionGeometryEvent; Vividium's own
 * ChunkMeshEvent API remains active and usable directly by mods.
 */
public class AddSectionGeometryHandler {
    public static void onChunkMesh(ChunkMeshEvent meshEvent) {
        // No-op on Forge 26.4.1
    }
}
