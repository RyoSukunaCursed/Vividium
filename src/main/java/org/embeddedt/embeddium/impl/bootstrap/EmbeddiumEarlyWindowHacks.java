package org.embeddedt.embeddium.impl.bootstrap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.IntSupplier;

/**
 * Early window bootstrap hook. In Minecraft 26.4.1 / Forge 68, window creation
 * is handled natively via SDL and RenderPearl, so NeoForge's ImmediateWindowProvider
 * hack is not required.
 */
public class EmbeddiumEarlyWindowHacks {
    private static final Logger LOGGER = LoggerFactory.getLogger("Vividium-FMLEarlyWindow");

    public static void createEarlyLaunchWindow(IntSupplier width, IntSupplier height) {
        LOGGER.debug("Skipping legacy NeoForge early window hack on Forge 26.4.1 (SDL/RenderPearl active)");
    }
}
