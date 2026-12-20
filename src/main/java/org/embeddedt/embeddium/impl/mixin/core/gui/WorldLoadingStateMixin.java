package org.embeddedt.embeddium.impl.mixin.core.gui;

import net.minecraft.client.multiplayer.LevelLoadTracker;
import org.spongepowered.asm.mixin.Mixin;

// Vanilla 26.4.1 LevelLoadTracker$WaitingForPlayerChunk.isReady() already uses mainCamera().blockPosition().
@Mixin(LevelLoadTracker.class)
public class WorldLoadingStateMixin {
}
