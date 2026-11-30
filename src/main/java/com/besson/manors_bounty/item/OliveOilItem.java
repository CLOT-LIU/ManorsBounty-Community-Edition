package com.besson.manors_bounty.item;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModFluids;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fluids.capability.wrappers.FluidBucketWrapper;

public class OliveOilItem
extends BucketItem {
    public OliveOilItem() {
        super(ManorsBountyModFluids.OLIVE_OIL, new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1));
    }

    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new FluidBucketWrapper(stack);
    }
}

