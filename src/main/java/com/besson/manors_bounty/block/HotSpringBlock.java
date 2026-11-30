package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModFluids;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class HotSpringBlock
extends LiquidBlock {
    public HotSpringBlock() {
        super(() -> (FlowingFluid)ManorsBountyModFluids.HOT_SPRING.get(), BlockBehaviour.Properties.of().mapColor(MapColor.WATER).strength(100.0f).noCollission().noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
    }
}

