package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModFluids;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class ChocolateIceCreamFluidBlock
extends LiquidBlock {
    public ChocolateIceCreamFluidBlock() {
        super(() -> (FlowingFluid)ManorsBountyModFluids.CHOCOLATE_ICE_CREAM_FLUID.get(), BlockBehaviour.Properties.of().mapColor(MapColor.WATER).strength(100.0f).noCollission().noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
    }
}

