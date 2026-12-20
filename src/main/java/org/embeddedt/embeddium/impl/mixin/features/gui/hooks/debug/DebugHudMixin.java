package org.embeddedt.embeddium.impl.mixin.features.gui.hooks.debug;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.embeddedt.embeddium.impl.Embeddium;
import org.embeddedt.embeddium.impl.render.EmbeddiumWorldRenderer;
import org.embeddedt.embeddium.impl.util.MathUtil;
import org.embeddedt.embeddium.impl.util.NativeBuffer;
import org.embeddedt.embeddium_integrity.MixinTaintDetector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.management.ManagementFactory;
import java.util.List;

import static org.embeddedt.embeddium.impl.Embeddium.MODNAME;

@Mixin(DebugScreenOverlay.class)
public abstract class DebugHudMixin {
    @Inject(method = "extractLines", at = @At("HEAD"))
    private void appendVividiumDebugInfo(GuiGraphicsExtractor graphics, List<String> lines, boolean left, CallbackInfo ci) {
        if (left) {
            return;
        }

        if (!lines.isEmpty()) {
            lines.add("");
        }

        lines.add("%s%s Renderer (%s)".formatted(MixinTaintDetector.getTaintingMods().isEmpty() ? ChatFormatting.GREEN : ChatFormatting.RED, MODNAME, Embeddium.getVersion()));

        if (!Minecraft.getInstance().showOnlyReducedInfo()) {
            var renderer = EmbeddiumWorldRenderer.instanceNullable();
            if (renderer != null) {
                lines.addAll(renderer.getDebugStrings());
            }
            lines.add(getNativeMemoryString());
        }
    }

    @Unique
    private static String getNativeMemoryString() {
        return "Off-Heap: +" + MathUtil.toMib(getNativeMemoryUsage()) + "MB";
    }

    @Unique
    private static long getNativeMemoryUsage() {
        return ManagementFactory.getMemoryMXBean().getNonHeapMemoryUsage().getUsed() + NativeBuffer.getTotalAllocated();
    }
}
