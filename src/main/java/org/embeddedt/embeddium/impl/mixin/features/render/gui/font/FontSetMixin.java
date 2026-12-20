package org.embeddedt.embeddium.impl.mixin.features.render.gui.font;

import net.minecraft.client.gui.font.CodepointMap;
import net.minecraft.client.gui.font.FontSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.IntFunction;

@Mixin(value = FontSet.class, priority = 500)
public abstract class FontSetMixin {
    @Shadow
    protected abstract FontSet.SelectedGlyphs computeGlyphInfo(int codePoint);

    /**
     * @author embeddedt
     * @reason avoid lambda/IntFunction dispatch overhead in vanilla
     */
    @Redirect(method = "getGlyph", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/font/CodepointMap;computeIfAbsent(ILjava/util/function/IntFunction;)Ljava/lang/Object;"))
    private Object getGlyphFast(CodepointMap<FontSet.SelectedGlyphs> instance, int i, IntFunction<FontSet.SelectedGlyphs> methodRef) {
        FontSet.SelectedGlyphs glyph = instance.get(i);

        if (glyph == null) {
            glyph = this.computeGlyphInfo(i);
            instance.put(i, glyph);
        }

        return glyph;
    }
}
