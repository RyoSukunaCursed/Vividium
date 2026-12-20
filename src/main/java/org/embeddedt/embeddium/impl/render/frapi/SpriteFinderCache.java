package org.embeddedt.embeddium.impl.render.frapi;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.Nullable;

public class SpriteFinderCache {
    private static final Finder NULL_FINDER = (u, v) -> null;

    public static Finder forBlockAtlas() {
        return NULL_FINDER;
    }

    public interface Finder {
        @Nullable TextureAtlasSprite findNearestSprite(float u, float v);
    }
}
