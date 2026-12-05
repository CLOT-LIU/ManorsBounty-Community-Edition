package com.besson.manors_bounty.block;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.AttachedStemBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StemGrownBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart2;

public class HamimelonAttachedStemBlock
extends AttachedStemBlock {
    public HamimelonAttachedStemBlock() {
        super((StemGrownBlock)BlocksPart2.HAMIMELON.get(), () -> (Item)ItemsPlain.HAMIMELON_SEED.get(), BlockBehaviour.Properties.of().sound(SoundType.CROP).instabreak().noCollission().noOcclusion().pushReaction(PushReaction.DESTROY));
    }
}

