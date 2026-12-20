package org.embeddedt.embeddium.impl.mixin.core.collections;

import net.minecraft.util.RandomSource;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import org.embeddedt.embeddium.impl.util.collections.WeightedRandomListExtended;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(WeightedList.class)
public class WeightedRandomListMixin<E> implements WeightedRandomListExtended<E> {
    @Shadow
    @Final
    private List<Weighted<E>> items;

    @Shadow
    @Final
    private int totalWeight;

    @Override
    @Nullable
    public E embeddium$getRandomItem(RandomSource random) {
        if (this.totalWeight <= 0) {
            return null;
        }
        return getAt(this.items, random.nextInt(this.totalWeight));
    }

    @Unique
    private static <T> T getAt(List<Weighted<T>> pool, int totalWeight) {
        int i = 0;
        int len = pool.size();
        Weighted<T> weighted;
        do {
            if (i >= len) {
                return null;
            }

            weighted = pool.get(i++);
            totalWeight -= weighted.weight();
        } while (totalWeight >= 0);
        return weighted.value();
    }
}
