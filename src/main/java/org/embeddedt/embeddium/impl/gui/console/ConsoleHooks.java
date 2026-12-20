package org.embeddedt.embeddium.impl.gui.console;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ConsoleHooks {
    public static void render(GuiGraphicsExtractor drawContext, double currentTime) {
        ConsoleRenderer.INSTANCE.update(Console.INSTANCE, currentTime);
        ConsoleRenderer.INSTANCE.draw(drawContext);
    }
}
