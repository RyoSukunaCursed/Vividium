package org.embeddedt.embeddium.impl.mixin.core.world.biome;

import org.embeddedt.embeddium.impl.world.BiomeSeedProvider;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ClientLevel.class)
public class ClientWorldMixin implements BiomeSeedProvider {
    @Override
    public long sodium$getBiomeSeed() {
        // ClientLevel.<init> no longer receives a biome seed in 26.4.1.
        return 0L;
    }
}