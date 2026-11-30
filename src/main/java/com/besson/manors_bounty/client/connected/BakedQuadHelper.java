package com.besson.manors_bounty.client.connected;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.util.Arrays;
import net.minecraft.client.renderer.block.model.BakedQuad;

public class BakedQuadHelper {
    private static final int INTS_PER_VERTEX = DefaultVertexFormat.BLOCK.getIntegerSize();
    private static final int UV_OFFSET = 4;

    public static BakedQuad clone(BakedQuad quad) {
        return new BakedQuad(Arrays.copyOf(quad.getVertices(), quad.getVertices().length), quad.getTintIndex(), quad.getDirection(), quad.getSprite(), quad.isShade());
    }

    public static float getU(int[] vertexData, int vertex) {
        return Float.intBitsToFloat(vertexData[vertex * INTS_PER_VERTEX + 4]);
    }

    public static float getV(int[] vertexData, int vertex) {
        return Float.intBitsToFloat(vertexData[vertex * INTS_PER_VERTEX + 4 + 1]);
    }

    public static void setU(int[] vertexData, int vertex, float u) {
        vertexData[vertex * BakedQuadHelper.INTS_PER_VERTEX + 4] = Float.floatToRawIntBits(u);
    }

    public static void setV(int[] vertexData, int vertex, float v) {
        vertexData[vertex * BakedQuadHelper.INTS_PER_VERTEX + 4 + 1] = Float.floatToRawIntBits(v);
    }
}

