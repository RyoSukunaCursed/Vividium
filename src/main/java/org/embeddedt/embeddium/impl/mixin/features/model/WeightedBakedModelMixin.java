package org.embeddedt.embeddium.impl.mixin.features.model;

import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.block.dispatch.WeightedVariants;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
import org.embeddedt.embeddium.impl.util.collections.WeightedRandomListExtended;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(WeightedVariants.class)
public class WeightedBakedModelMixin {
    @Shadow
    @Final
    private WeightedList<BlockStateModel> list;

    /**
     * @author JellySquid
     * @reason Avoid excessive object allocations
     */
    @Overwrite
    public void collectParts(RandomSource random, List<BlockStateModelPart> parts) {
        var model = ((WeightedRandomListExtended<BlockStateModel>) (Object) this.list).embeddium$getRandomItem(random);
        if (model != null) {
            model.collectParts(random, parts);
        }
    }
}
