package org.embeddedt.embeddium.impl.mixin.core.render;

import org.embeddedt.embeddium.impl.render.matrix_stack.CachingPoseStack;
import org.spongepowered.asm.mixin.Mixin;
import com.mojang.blaze3d.vertex.PoseStack;

// Vanilla 26.4.1 PoseStack already caches Pose objects via an internal List<Pose> and lastIndex.
@Mixin(value = PoseStack.class, priority = 900)
public abstract class MatrixStackMixin implements CachingPoseStack {
    @Override
    public void embeddium$setCachingEnabled(boolean flag) {
    }
}
