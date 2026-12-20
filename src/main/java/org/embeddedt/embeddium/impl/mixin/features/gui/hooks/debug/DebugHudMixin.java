package org.embeddedt.embeddium.impl.mixin.features.gui.hooks.debug;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.gui.components.debug.DebugColumn;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugGroupContents;
import net.minecraft.network.chat.Component;
import org.embeddedt.embeddium.impl.Embeddium;
import org.embeddedt.embeddium.impl.render.EmbeddiumWorldRenderer;
import org.embeddedt.embeddium.impl.util.MathUtil;
import org.embeddedt.embeddium.impl.util.NativeBuffer;
import org.embeddedt.embeddium_integrity.MixinTaintDetector;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

import static org.embeddedt.embeddium.impl.Embeddium.MODNAME;

@Mixin(DebugScreenOverlay.class)
public abstract class DebugHudMixin {
    @Shadow
    @Final
    private DebugColumn rightColumn;

    @Shadow
    @Final
    private Font font;

    @Unique
    private static final DebugGroup VIVIDIUM_DEBUG_GROUP = new DebugGroup(
            Component.literal(MODNAME),
            OptionalInt.empty(),
            Optional.of(DebugColumn.Side.RIGHT)
    ) {};

    @Inject(
            method = "extractRenderState",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/components/debug/DebugColumn;newFrame()V",
                    ordinal = 1,
                    shift = At.Shift.AFTER
            )
    )
    private void appendVividiumDebugInfo(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        List<String> strings = new ArrayList<>();
        strings.add("%s%s Renderer (%s)".formatted(MixinTaintDetector.getTaintingMods().isEmpty() ? ChatFormatting.GREEN : ChatFormatting.RED, MODNAME, Embeddium.getVersion()));

        if (!Minecraft.getInstance().showOnlyReducedInfo()) {
            var renderer = EmbeddiumWorldRenderer.instanceNullable();
            if (renderer != null) {
                strings.addAll(renderer.getDebugStrings());
            }
            strings.add(getNativeMemoryString());
        }

        this.rightColumn.add(new DebugGroupContents(VIVIDIUM_DEBUG_GROUP, strings, List.of(), List.of()), graphics, this.font, Integer.MAX_VALUE);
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
