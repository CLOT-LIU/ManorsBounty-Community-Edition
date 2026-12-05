package com.besson.manors_bounty.init;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

/**
 * 方块注册总入口。
 * 方块按原始注册顺序分块存放于 BlocksPart1 ~ BlocksPartN；
 * 静态块必须按序号顺序初始化，因为部分方块构造器会引用其他方块实例。
 */
public class ManorsBountyModBlocks {
    public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create((IForgeRegistry) ForgeRegistries.BLOCKS, (String) "manors_bounty");

    static {
        BlocksPart1.init();
        BlocksPart2.init();
        BlocksPart3.init();
        BlocksPart4.init();
        BlocksPart5.init();
        BlocksPart6.init();
    }
}
