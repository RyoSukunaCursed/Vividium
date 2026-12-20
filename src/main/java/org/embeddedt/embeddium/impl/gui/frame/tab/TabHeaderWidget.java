package org.embeddedt.embeddium.impl.gui.frame.tab;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import org.embeddedt.embeddium.impl.Embeddium;
import org.embeddedt.embeddium.impl.gui.widgets.FlatButtonWidget;
import org.embeddedt.embeddium.api.math.Dim2i;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraftforge.fml.ModList;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class TabHeaderWidget extends FlatButtonWidget {
    private static final Identifier FALLBACK_LOCATION = Identifier.withDefaultNamespace("textures/misc/unknown_pack.png");

    private static final Set<String> erroredLogos = new HashSet<>();
    private final Identifier logoTexture;

    public static MutableComponent getLabel(String modId) {
        return (switch(modId) {
            // TODO handle long mod names better, this is the only one we know of right now
            case "sspb" -> Component.literal("SSPB");
            default -> Tab.idComponent(modId);
        }).withStyle(s -> s.withUnderlined(true));
    }

    public TabHeaderWidget(Dim2i dim, String modId) {
        super(dim, getLabel(modId), () -> {});
        Optional<String> logoFile = erroredLogos.contains(modId) ? Optional.empty() : ModList.getModContainerById(modId).flatMap(c -> c.getModInfo().getLogoFile());
        Identifier texture = null;
        if (logoFile.isPresent()) {
            var modFileInfo = ModList.getModFileById(modId);
            if (modFileInfo != null) {
                Path logoPath = modFileInfo.getFile().findResource(logoFile.get());
                if (Files.exists(logoPath)) {
                    try (InputStream stream = Files.newInputStream(logoPath)) {
                        NativeImage logo = NativeImage.read(stream);
                        if (logo.getWidth() != logo.getHeight()) {
                            logo.close();
                            throw new IOException("Logo " + logoFile.get() + " for " + modId + " is not square");
                        }
                        Identifier textureId = Identifier.fromNamespaceAndPath(Embeddium.MODID, "logo/" + modId);
                        texture = textureId;
                        Minecraft.getInstance().getTextureManager().registerProvider(
                                textureId,
                                new ExternalTextureProvider(TextureResources.from2dImage(textureId::toString, logo))
                        );
                    } catch (IOException e) {
                        erroredLogos.add(modId);
                        Embeddium.logger().error("Exception reading logo for " + modId, e);
                    }
                }
            }
        }
        this.logoTexture = texture;
    }

    @Override
    protected int getLeftAlignedTextOffset() {
        return super.getLeftAlignedTextOffset() + Minecraft.getInstance().font.lineHeight;
    }

    @Override
    protected boolean isHovered(int mouseX, int mouseY) {
        return false;
    }

    @Override
    public void render(GuiGraphicsExtractor drawContext, int mouseX, int mouseY, float delta) {
        super.render(drawContext, mouseX, mouseY, delta);

        Identifier icon = Objects.requireNonNullElse(this.logoTexture, FALLBACK_LOCATION);
        int fontHeight = Minecraft.getInstance().font.lineHeight;
        int imgY = this.dim.getCenterY() - (fontHeight / 2);
        drawContext.blit(GuiPipeline.TEXTURED, icon, this.dim.x() + 5, imgY, 0.0f, 0.0f, fontHeight, fontHeight, fontHeight, fontHeight);
    }
}
