package com.besson.manors_bounty.client.connected;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.besson.manors_bounty.client.connected.BakedQuadHelper;
import com.besson.manors_bounty.client.connected.CTSpriteShiftEntry;
import com.besson.manors_bounty.client.connected.FullCTType;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;

public class CTModel
extends BakedModelWrapper<BakedModel> {
    public static final ModelProperty<CTData> CT_PROPERTY = new ModelProperty();
    private final CTSpriteShiftEntry spriteShift;
    private final Block targetBlock;
    private final boolean isPane;

    public CTModel(BakedModel originalModel, CTSpriteShiftEntry spriteShift, Block targetBlock) {
        this(originalModel, spriteShift, targetBlock, false);
    }

    public CTModel(BakedModel originalModel, CTSpriteShiftEntry spriteShift, Block targetBlock, boolean isPane) {
        super(originalModel);
        this.spriteShift = spriteShift;
        this.targetBlock = targetBlock;
        this.isPane = isPane;
    }

    @Nonnull
    public ModelData getModelData(@Nonnull BlockAndTintGetter world, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nonnull ModelData modelData) {
        return ModelData.builder().with(CT_PROPERTY, this.createCTData(world, pos, state)).build();
    }

    private CTData createCTData(BlockAndTintGetter world, BlockPos pos, BlockState state) {
        CTData data = new CTData();
        if (this.isPane) {
            data.sameAbove = world.getBlockState(pos.above()).getBlock() == this.targetBlock;
            data.sameBelow = world.getBlockState(pos.below()).getBlock() == this.targetBlock;
        }
        for (Direction face : Direction.values()) {
            boolean positive = face.getAxisDirection() == Direction.AxisDirection.POSITIVE;
            Direction h = CTModel.getRightDirection(face);
            Direction v = CTModel.getUpDirection(face);
            if (positive) {
                h = h.getOpposite();
            }
            if (face == Direction.DOWN) {
                v = v.getOpposite();
                h = h.getOpposite();
            }
            boolean flipH = this.isPane && !face.getAxis().isVertical() && face.getAxisDirection() == Direction.AxisDirection.NEGATIVE;
            int sh = flipH ? -1 : 1;
            boolean up = this.testConnection(world, pos, new Direction[]{v});
            boolean down = this.testConnection(world, pos, new Direction[]{v.getOpposite()});
            boolean left = this.testConnection(world, pos, new Direction[]{sh < 0 ? h : h.getOpposite()});
            boolean right = this.testConnection(world, pos, new Direction[]{sh < 0 ? h.getOpposite() : h});

            boolean topLeft = up && left && this.testConnection(world, pos, new Direction[]{v, sh < 0 ? h : h.getOpposite()});
            boolean topRight = up && right && this.testConnection(world, pos, new Direction[]{v, sh < 0 ? h.getOpposite() : h});
            boolean bottomLeft = down && left && this.testConnection(world, pos, new Direction[]{v.getOpposite(), sh < 0 ? h : h.getOpposite()});
            boolean bottomRight = down && right && this.testConnection(world, pos, new Direction[]{v.getOpposite(), sh < 0 ? h.getOpposite() : h});

            int index = FullCTType.getTextureIndex(up, down, left, right, topLeft, topRight, bottomLeft, bottomRight);
            data.put(face, index);
        }
        return data;
    }

    private boolean testConnection(BlockAndTintGetter world, BlockPos pos, Direction ... offsets) {
        BlockPos checkPos = pos;
        for (Direction d : offsets) {
            checkPos = checkPos.relative(d);
        }
        return world.getBlockState(checkPos).getBlock() == this.targetBlock;
    }

    private static Direction getUpDirection(Direction face) {
        return switch (face) {
            case UP -> Direction.NORTH;
            case DOWN -> Direction.NORTH;
            default -> Direction.UP;
        };
    }

    private static Direction getRightDirection(Direction face) {
        return switch (face) {
            default -> throw new IncompatibleClassChangeError();
            case UP -> Direction.WEST;
            case DOWN -> Direction.WEST;
            case NORTH -> Direction.WEST;
            case SOUTH -> Direction.WEST;
            case EAST -> Direction.SOUTH;
            case WEST -> Direction.SOUTH;
        };
    }

    @Nonnull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @Nonnull RandomSource rand, @Nonnull ModelData extraData, @Nullable RenderType renderType) {
        List<BakedQuad> quads = super.getQuads(state, side, rand, extraData, renderType);
        if (!extraData.has(CT_PROPERTY)) {
            return quads;
        }
        CTData data = (CTData)extraData.get(CT_PROPERTY);
        if (data == null) {
            return quads;
        }
        TextureAtlasSprite originalSprite = this.spriteShift.getOriginal();
        quads = new ArrayList<BakedQuad>(quads);
        if (this.isPane) {
            if (side == Direction.UP && data.sameAbove || side == Direction.DOWN && data.sameBelow) {
                return List.of();
            }
            if (side == null && (data.sameAbove || data.sameBelow)) {
                quads = new ArrayList<BakedQuad>(quads);
                quads.removeIf(quad -> {
                    Direction dir = quad.getDirection();
                    return dir == Direction.UP && data.sameAbove || dir == Direction.DOWN && data.sameBelow;
                });
            }
        }
        for (int i = 0; i < quads.size(); ++i) {
            int index;
            BakedQuad quad2 = (BakedQuad)quads.get(i);
            if (quad2.getSprite() != originalSprite || (index = data.get(quad2.getDirection())) == -1) continue;
            BakedQuad newQuad = BakedQuadHelper.clone(quad2);
            int[] vertexData = newQuad.getVertices();
            for (int vertex = 0; vertex < 4; ++vertex) {
                float u = BakedQuadHelper.getU(vertexData, vertex);
                float v = BakedQuadHelper.getV(vertexData, vertex);
                BakedQuadHelper.setU(vertexData, vertex, this.spriteShift.getTargetU(u, index));
                BakedQuadHelper.setV(vertexData, vertex, this.spriteShift.getTargetV(v, index));
            }
            quads.set(i, newQuad);
        }
        return quads;
    }

    public static class CTData {
        private final int[] indices = new int[6];
        boolean sameAbove;
        boolean sameBelow;

        public CTData() {
            Arrays.fill(this.indices, -1);
        }

        public void put(Direction face, int index) {
            this.indices[face.get3DDataValue()] = index;
        }

        public int get(Direction face) {
            return this.indices[face.get3DDataValue()];
        }
    }
}

