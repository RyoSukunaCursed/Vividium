package org.embeddedt.embeddium.impl.mixin.core;

import net.minecraft.SystemReport;
import net.minecraftforge.logging.CrashReportExtender;
import org.embeddedt.embeddium_integrity.MixinTaintDetector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CrashReportExtender.class)
public class CrashReportExtenderMixin {
    @Inject(method = "extendSystemReport", at = @At("RETURN"), remap = false)
    private static void injectEmbeddiumTaintHeader(SystemReport systemReport, CallbackInfo ci) {
        try {
            var mods = MixinTaintDetector.getTaintingMods();
            if (!mods.isEmpty()) {
                systemReport.setDetail("Vividium Taint", () -> "[" + String.join(", ", mods) + "]");
            }
        } catch (Throwable ignored) {
            // fail-safe, we absolutely do not want to crash during crash report generation
        }
    }
}
