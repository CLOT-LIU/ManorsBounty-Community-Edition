package com.besson.manors_bounty.event;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.Event;

public class FurnaceCanBurnEvent
extends Event {
    private final ItemStack item;
    private final ItemStack fuel;
    private final int litTime;

    public FurnaceCanBurnEvent(ItemStack item, ItemStack fuel, int litTime) {
        this.fuel = fuel;
        this.item = item;
        this.litTime = litTime;
    }

    public ItemStack getFuel() {
        return this.fuel;
    }

    public ItemStack getItem() {
        return this.item;
    }

    public int getLitTime() {
        return this.litTime;
    }

    public boolean isCancelable() {
        return true;
    }
}

