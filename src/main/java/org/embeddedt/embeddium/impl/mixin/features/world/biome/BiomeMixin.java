package org.embeddedt.embeddium.impl.mixin.features.world.biome;

import org.embeddedt.embeddium.impl.world.biome.BiomeColorMaps;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Biome.class, priority = 800)
public abstract class BiomeMixin {
    @Shadow
    private BiomeSpecialEffects specialEffects;

    @Shadow
    private Biome.ClimateSettings climateSettings;

    @Unique
    private int defaultColorIndex;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void setupColors(CallbackInfo ci) {
        this.defaultColorIndex = this.getDefaultColorIndex();
    }

    /**
     * @author JellySquid
     * @reason Avoid unnecessary allocations
     */
    @Overwrite
    public int getGrassColor(double x, double z) {
        var override = this.specialEffects.grassColorOverride().orElse(null);
        int color = override != null ? override.intValue() : BiomeColorMaps.getGrassColor(this.defaultColorIndex);

        var modifier = this.specialEffects.grassColorModifier();

        if (modifier != BiomeSpecialEffects.GrassColorModifier.NONE) {
            color = modifier.modifyColor(x, z, color);
        }

        return color;
    }

    /**
     * @author JellySquid
     * @reason Avoid allocations
     */
    @Overwrite
    public int getFoliageColor() {
        var override = this.specialEffects.foliageColorOverride().orElse(null);
        return override != null ? override.intValue() : BiomeColorMaps.getFoliageColor(this.defaultColorIndex);
    }

    @Unique
    private int getDefaultColorIndex() {
        double temperature = Math.clamp(this.climateSettings.temperature(), 0.0F, 1.0F);
        double humidity = Math.clamp(this.climateSettings.downfall(), 0.0F, 1.0F);

        return BiomeColorMaps.getIndex(temperature, humidity);
    }
}
