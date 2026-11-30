package com.besson.manors_bounty.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class PolishedMarbleBrickStairsBlock
extends StairBlock {
    public PolishedMarbleBrickStairsBlock() {
        super(() -> Blocks.AIR.defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(1.5f, 6.0f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
    }

    public float getExplosionResistance() {
        return 6.0f;
    }

    public boolean isRandomlyTicking(BlockState state) {
        return false;
    }
}

