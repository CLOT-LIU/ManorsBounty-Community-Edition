package com.besson.manors_bounty.compat.jade;

import com.besson.manors_bounty.BerryBushBlock;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum TrimmedBushComponentProvider implements IBlockComponentProvider {
    INSTANCE;

    private static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath("manors_bounty", "trimmed_bush");

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        BlockState state = accessor.getBlockState();
        Block block = state.getBlock();
        if (block instanceof BerryBushBlock bush) {
            int age = state.getValue(BerryBushBlock.AGE);
            int maxAge = bush.getMaxAge();
            if (age < maxAge) {
                int percent = age * 100 / maxAge;
                tooltip.add(Component.translatable("tooltip.jade.crop_growth", percent + "%"));
            } else {
                tooltip.add(Component.translatable("tooltip.jade.crop_growth", Component.translatable("tooltip.jade.crop_mature").withStyle(ChatFormatting.GREEN)));
            }
            if (state.getValue(BerryBushBlock.TRIMMED)) {
                tooltip.add(Component.translatable("tips.manors_bounty.trimmed"));
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return UID;
    }
}
