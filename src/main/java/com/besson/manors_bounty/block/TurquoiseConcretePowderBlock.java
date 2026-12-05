package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ConcretePowderBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import com.besson.manors_bounty.init.BlocksPart3;

public class TurquoiseConcretePowderBlock
extends ConcretePowderBlock {
    public TurquoiseConcretePowderBlock() {
        super((Block)BlocksPart3.TURQUOISE_CONCRETE.get(), BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).sound(SoundType.SNOW).strength(0.5f).instrument(NoteBlockInstrument.SNARE));
    }

    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 15;
    }
}

