package org.embeddedt.embeddium.impl.mixin.features.model;

import org.embeddedt.embeddium.impl.Embeddium;
import net.minecraft.client.resources.model.cuboid.CuboidModelElement;
import org.embeddedt.embeddium.impl.model.EpsilonizableBlockElement;
import org.embeddedt.embeddium.impl.util.PlatformUtil;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(CuboidModelElement.class)
public class BlockElementMixin implements EpsilonizableBlockElement {
    @Shadow
    @Final
    private Vector3fc from;
    @Shadow
    @Final
    private Vector3fc to;

    private boolean embeddium$hasEpsilonized;

    @Override
    public synchronized void embeddium$epsilonize() {
        if(!embeddium$hasEpsilonized) {
            embeddium$hasEpsilonized = true;
            if (!PlatformUtil.isLoadValid() || !Embeddium.options().performance.useCompactVertexFormat) {
                return;
            }
            if (from instanceof Vector3f f) {
                embeddium$epsilonize(f);
            }
            if (to instanceof Vector3f t) {
                embeddium$epsilonize(t);
            }
        }
    }

    private static void embeddium$epsilonize(Vector3f v) {
        v.x = embeddium$epsilonize(v.x);
        v.y = embeddium$epsilonize(v.y);
        v.z = embeddium$epsilonize(v.z);
    }

    private static final float EMBEDDIUM$MINIMUM_EPSILON = 0.008f;

    private static float embeddium$epsilonize(float f) {
        int roundedCoord = Math.round(f);
        float difference = f - roundedCoord;
        // Ignore components that are integers or far enough away from a texel for epsilonizing to be unnecessary
        if(difference == 0 || Math.abs(difference) >= EMBEDDIUM$MINIMUM_EPSILON) {
            return f;
        } else {
            // "Push" the coordinate slightly further away from the texel so z-fighting is less likely
            // This maps e.g. 0.001 -> 0.01, which should be enough
            return roundedCoord + (difference * 10);
        }
    }
}
