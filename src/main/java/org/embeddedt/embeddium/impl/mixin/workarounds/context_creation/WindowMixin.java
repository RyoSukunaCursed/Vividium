package org.embeddedt.embeddium.impl.mixin.workarounds.context_creation;

import com.mojang.blaze3d.platform.Window;
import org.spongepowered.asm.mixin.Mixin;

/**
 * In Minecraft 26.4.1, window and graphics context creation is handled via SDL and RenderPearl.
 */
@Mixin(Window.class)
public class WindowMixin {
}
