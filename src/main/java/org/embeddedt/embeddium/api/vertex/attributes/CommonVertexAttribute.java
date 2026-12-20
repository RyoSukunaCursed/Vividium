package org.embeddedt.embeddium.api.vertex.attributes;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.renderpearl.api.GpuFormat;

public enum CommonVertexAttribute {
    POSITION(DefaultVertexFormat.POSITION_SEMANTIC_NAME, GpuFormat.RGB32_FLOAT),
    COLOR(DefaultVertexFormat.COLOR_SEMANTIC_NAME, GpuFormat.RGBA8_UNORM),
    TEXTURE(DefaultVertexFormat.UV0_SEMANTIC_NAME, GpuFormat.RG32_FLOAT),
    OVERLAY(DefaultVertexFormat.UV1_SEMANTIC_NAME, GpuFormat.RG16_SINT),
    LIGHT(DefaultVertexFormat.UV2_SEMANTIC_NAME, GpuFormat.RG16_SINT),
    NORMAL(DefaultVertexFormat.NORMAL_SEMANTIC_NAME, GpuFormat.RGBA8_SNORM);

    private final String semanticName;
    private final GpuFormat format;

    public static final int COUNT = CommonVertexAttribute.values().length;

    CommonVertexAttribute(String semanticName, GpuFormat format) {
        this.semanticName = semanticName;
        this.format = format;
    }

    public static CommonVertexAttribute getCommonType(VertexFormatElement element) {
        for (var type : CommonVertexAttribute.values()) {
            if (type.semanticName.equals(element.name())) {
                return type;
            }
        }

        return null;
    }

    public int getByteLength() {
        return this.format.blockSize();
    }
}
