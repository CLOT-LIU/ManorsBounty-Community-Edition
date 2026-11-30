package com.besson.manors_bounty.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.properties.Property;

public class PlateBlockEntityRenderer<T extends RandomizableContainerBlockEntity>
implements BlockEntityRenderer<T> {
    private static final float[][][] LAYOUT = new float[][][]{new float[][]{{0.5f, 0.375f}}, new float[][]{{0.7f, 0.375f}, {0.3f, 0.375f}}, new float[][]{{0.55f, 0.675f}, {0.7f, 0.225f}, {0.3f, 0.225f}}, new float[][]{{0.55f, 0.675f}, {0.7f, 0.225f}, {0.3f, 0.225f}, {0.5f, 0.4f}}};
    private static final float[] Y_OFFSETS = new float[]{0.175f, 0.1751f, 0.1752f, 0.2175f};
    private static final float[][] TILTS = new float[][]{{0.0f}, {22.5f, -22.5f}, {-45.0f, 22.5f, -22.5f}, {-45.0f, 22.5f, -22.5f, 0.0f}};

    public PlateBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    public void render(T blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        int count = 0;
        for (int i = 0; i < 4; ++i) {
            if (blockEntity.getItem(i).isEmpty()) continue;
            ++count;
        }
        if (count == 0) {
            return;
        }
        Direction facing = Direction.NORTH;
        if (blockEntity.getBlockState().hasProperty((Property)HorizontalDirectionalBlock.FACING)) {
            facing = (Direction)blockEntity.getBlockState().getValue((Property)HorizontalDirectionalBlock.FACING);
        }
        float facingAngle = switch (facing) {
            case SOUTH -> 180.0f;
            case WEST -> 90.0f;
            case EAST -> -90.0f;
            default -> 0.0f;
        };
        float[][] positions = LAYOUT[count - 1];
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        int rendered = 0;
        for (int i = 0; i < 4 && rendered < count; ++i) {
            ItemStack stack = blockEntity.getItem(i);
            if (stack.isEmpty()) continue;
            float localX = positions[rendered][0] - 0.5f;
            float localZ = positions[rendered][1] - 0.5f;
            float y = rendered < 3 ? Y_OFFSETS[rendered] : Y_OFFSETS[3];
            poseStack.pushPose();
            poseStack.translate(0.5f, y, 0.5f);
            poseStack.mulPose(Axis.YP.rotationDegrees(facingAngle));
            poseStack.translate(localX, 0.0f, localZ);
            float tilt = TILTS[count - 1][rendered];
            poseStack.mulPose(Axis.XP.rotationDegrees(-90.0f));
            poseStack.mulPose(Axis.ZP.rotationDegrees(180.0f + tilt));
            poseStack.scale(0.9f, 0.9f, 1.5f);
            itemRenderer.renderStatic(stack, ItemDisplayContext.GROUND, packedLight, packedOverlay, poseStack, bufferSource, blockEntity.getLevel(), 0);
            poseStack.popPose();
            ++rendered;
        }
    }
}

