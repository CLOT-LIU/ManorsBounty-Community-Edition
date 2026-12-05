package com.besson.manors_bounty.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.besson.manors_bounty.block.entity.EggIncubatorBlockEntity;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import org.joml.Quaternionf;
import com.besson.manors_bounty.init.BlocksPart5;

public class EggIncubatorBlockEntityRenderer
implements BlockEntityRenderer<EggIncubatorBlockEntity> {
    private static final float[][][] EGG_LAYOUT = new float[][][]{new float[][]{{0.5165f, 0.4845f}}, new float[][]{{0.375f, 0.375f}, {0.6686f, 0.625f}}, new float[][]{{0.498f, 0.3125f}, {0.6875f, 0.5829f}, {0.375f, 0.6445f}}};
    private static final float EGG_Y = 1.0f;
    private static final float EGG_SCALE = 1.8f;
    private static final Quaternionf[] EGG_ROTATIONS = new Quaternionf[]{new Quaternionf(-0.0784f, -0.1033f, 0.1005f, 0.9864f), new Quaternionf(0.0285f, -0.1618f, -0.1293f, 0.9779f), new Quaternionf(0.1048f, -0.0884f, 0.1624f, 0.9772f)};

    public EggIncubatorBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    public void render(EggIncubatorBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        int eggCount = 0;
        for (int i = 0; i < 3; ++i) {
            if (blockEntity.getItem(i).isEmpty()) continue;
            ++eggCount;
        }
        if (eggCount == 0) {
            return;
        }
        float[][] positions = EGG_LAYOUT[eggCount - 1];
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        int rendered = 0;
        for (int i = 0; i < 3 && rendered < eggCount; ++i) {
            ItemStack stack = blockEntity.getItem(i);
            if (stack.isEmpty()) continue;
            ItemStack displayStack = EggIncubatorBlockEntityRenderer.getEggDisplayStack(stack);
            poseStack.pushPose();
            poseStack.translate(positions[rendered][0], 1.0f, positions[rendered][1]);
            poseStack.mulPose(EGG_ROTATIONS[rendered]);
            poseStack.scale(1.8f, 1.8f, 1.8f);
            itemRenderer.renderStatic(displayStack, ItemDisplayContext.GROUND, packedLight, packedOverlay, poseStack, bufferSource, blockEntity.getLevel(), 0);
            poseStack.popPose();
            ++rendered;
        }
    }

    private static ItemStack getEggDisplayStack(ItemStack eggStack) {
        String id;
        Item blockItem;
        if (eggStack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:block_eggs")))) {
            String id2 = ForgeRegistries.ITEMS.getKey(eggStack.getItem()).toString() + "_block";
            Item blockItem2 = (Item)ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(id2));
            if (blockItem2 != null) {
                return new ItemStack((ItemLike)blockItem2);
            }
        } else if (eggStack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:minecraft_block_eggs"))) && (blockItem = (Item)ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(id = (ForgeRegistries.ITEMS.getKey(eggStack.getItem()).toString() + "_block").replace("minecraft:", "manors_bounty:")))) != null) {
            return new ItemStack((ItemLike)blockItem);
        }
        return new ItemStack((ItemLike)((Block)BlocksPart5.EGG_BLOCK.get()).asItem());
    }
}

