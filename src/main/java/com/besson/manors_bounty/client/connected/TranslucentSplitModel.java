package com.besson.manors_bounty.client.connected;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.ChunkRenderTypeSet;
import net.minecraftforge.client.model.IDynamicBakedModel;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TranslucentSplitModel
implements IDynamicBakedModel {
    private static final ChunkRenderTypeSet RENDER_TYPES = ChunkRenderTypeSet.of((RenderType[])new RenderType[]{RenderType.cutout(), RenderType.translucent()});
    private final BakedModel original;
    private final Map<Direction, List<BakedQuad>> solidQuads = new HashMap<Direction, List<BakedQuad>>();
    private final Map<Direction, List<BakedQuad>> translucentQuads = new HashMap<Direction, List<BakedQuad>>();
    private boolean analyzed = false;

    public TranslucentSplitModel(BakedModel original) {
        this.original = original;
    }

    private void analyze() {
        if (this.analyzed) {
            return;
        }
        this.analyzed = true;
        for (Direction dir : new Direction[]{null, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.UP, Direction.DOWN}) {
            ArrayList<BakedQuad> solid = new ArrayList<BakedQuad>();
            ArrayList<BakedQuad> translucent = new ArrayList<BakedQuad>();
            List<BakedQuad> quads = this.original.getQuads(null, dir, RandomSource.create());
            for (BakedQuad quad : quads) {
                if (TranslucentSplitModel.hasTranslucentPixels(quad)) {
                    translucent.add(quad);
                    continue;
                }
                solid.add(quad);
            }
            this.solidQuads.put(dir, solid);
            this.translucentQuads.put(dir, translucent);
        }
    }

    private static boolean hasTranslucentPixels(BakedQuad quad) {
        TextureAtlasSprite sprite = quad.getSprite();
        SpriteContents contents = sprite.contents();
        NativeImage image = contents.getOriginalImage();
        if (image == null) {
            return false;
        }
        int[] vertices = quad.getVertices();
        int vertexSize = 8;
        float minU = Float.MAX_VALUE;
        float maxU = -3.4028235E38f;
        float minV = Float.MAX_VALUE;
        float maxV = -3.4028235E38f;
        for (int i = 0; i < 4; ++i) {
            float u = Float.intBitsToFloat(vertices[i * vertexSize + 4]);
            float v = Float.intBitsToFloat(vertices[i * vertexSize + 5]);
            minU = Math.min(minU, u);
            maxU = Math.max(maxU, u);
            minV = Math.min(minV, v);
            maxV = Math.max(maxV, v);
        }
        int width = contents.width();
        int height = contents.height();
        float uSpan = sprite.getU1() - sprite.getU0();
        float vSpan = sprite.getV1() - sprite.getV0();
        if (uSpan == 0.0f || vSpan == 0.0f) {
            return false;
        }
        int px0 = Math.max(0, (int)((minU - sprite.getU0()) / uSpan * (float)width));
        int py0 = Math.max(0, (int)((minV - sprite.getV0()) / vSpan * (float)height));
        int px1 = Math.min(width - 1, (int)((maxU - sprite.getU0()) / uSpan * (float)width));
        int py1 = Math.min(height - 1, (int)((maxV - sprite.getV0()) / vSpan * (float)height));
        for (int px = px0; px <= px1; ++px) {
            for (int py = py0; py <= py1; ++py) {
                int rgba = image.getPixelRGBA(px, py);
                int alpha = rgba >> 24 & 0xFF;
                if (alpha <= 0 || alpha >= 255) continue;
                return true;
            }
        }
        return false;
    }

    @NotNull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData extraData, @Nullable RenderType renderType) {
        this.analyze();
        if (renderType == RenderType.cutout()) {
            return this.solidQuads.getOrDefault(side, List.of());
        }
        if (renderType == RenderType.translucent()) {
            return this.translucentQuads.getOrDefault(side, List.of());
        }
        ArrayList<BakedQuad> all = new ArrayList<BakedQuad>();
        all.addAll((Collection)this.solidQuads.getOrDefault(side, List.of()));
        all.addAll((Collection)this.translucentQuads.getOrDefault(side, List.of()));
        return all;
    }

    public ChunkRenderTypeSet getRenderTypes(@NotNull BlockState state, @NotNull RandomSource rand, @NotNull ModelData data) {
        return RENDER_TYPES;
    }

    public boolean useAmbientOcclusion() {
        return this.original.useAmbientOcclusion();
    }

    public boolean isGui3d() {
        return this.original.isGui3d();
    }

    public boolean usesBlockLight() {
        return this.original.usesBlockLight();
    }

    public boolean isCustomRenderer() {
        return this.original.isCustomRenderer();
    }

    public TextureAtlasSprite getParticleIcon() {
        return this.original.getParticleIcon();
    }

    public ItemOverrides getOverrides() {
        return this.original.getOverrides();
    }

    public ItemTransforms getTransforms() {
        return this.original.getTransforms();
    }
}

